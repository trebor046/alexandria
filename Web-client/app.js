// =====================================================================
// ALEXANDRIA — Web-client
// Consome a API REST do backend Spring Boot (http://localhost:8080)
// =====================================================================

const API_BASE = "http://localhost:8080/api";

// Estado simples: livro atualmente selecionado para comentários
let livroSelecionadoId = null;

// ---------------------------------------------------------------------
// Helpers de UI
// ---------------------------------------------------------------------
const $ = (id) => document.getElementById(id);

function mostrarMensagem(texto, tipo = "erro") {
  const el = $("mensagem");
  el.textContent = texto;
  el.className = `mensagem ${tipo}`;
  // Mensagem some sozinha depois de 4s
  clearTimeout(mostrarMensagem._timer);
  mostrarMensagem._timer = setTimeout(() => {
    el.className = "mensagem oculto";
  }, 4000);
}

// ---------------------------------------------------------------------
// Wrapper genérico de fetch com tratamento de erro básico
// ---------------------------------------------------------------------
async function apiFetch(caminho, opcoes = {}) {
  try {
    const resp = await fetch(`${API_BASE}${caminho}`, {
      headers: { "Content-Type": "application/json" },
      ...opcoes,
    });

    if (!resp.ok) {
      throw new Error(`Erro ${resp.status}: ${resp.statusText}`);
    }

    // DELETE costuma vir sem corpo
    if (resp.status === 204) return null;

    const texto = await resp.text();
    return texto ? JSON.parse(texto) : null;
  } catch (err) {
    // Falha de rede (API offline) cai aqui
    if (err instanceof TypeError) {
      throw new Error(
        "Não foi possível conectar à API. Verifique se o backend está rodando em " +
          API_BASE
      );
    }
    throw err;
  }
}

// =====================================================================
// LIVROS
// =====================================================================

async function carregarLivros() {
  try {
    const livros = await apiFetch("/livro");
    renderizarLivros(livros || []);
  } catch (err) {
    mostrarMensagem(err.message, "erro");
    $("lista-livros").innerHTML =
      '<tr><td colspan="6" class="vazio">Erro ao carregar livros.</td></tr>';
  }
}

function renderizarLivros(livros) {
  const tbody = $("lista-livros");

  if (livros.length === 0) {
    tbody.innerHTML =
      '<tr><td colspan="6" class="vazio">Nenhum livro cadastrado.</td></tr>';
    return;
  }

  tbody.innerHTML = "";
  livros.forEach((livro) => {
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td><button class="titulo-link" data-acao="comentarios">${escapar(
        livro.titulo
      )}</button></td>
      <td>${escapar(livro.autor || "")}</td>
      <td>${livro.anoLancamento ?? ""}</td>
      <td>${livro.numeroPaginas ?? ""}</td>
      <td>${livro.quantidadeDisponivel ?? ""}</td>
      <td>
        <div class="acoes-tabela">
          <button class="btn btn-secundario btn-pequeno" data-acao="editar">Editar</button>
          <button class="btn btn-perigo btn-pequeno" data-acao="excluir">Excluir</button>
        </div>
      </td>
    `;

    tr.querySelector('[data-acao="comentarios"]').addEventListener("click", () =>
      abrirComentarios(livro)
    );
    tr.querySelector('[data-acao="editar"]').addEventListener("click", () =>
      preencherFormulario(livro)
    );
    tr.querySelector('[data-acao="excluir"]').addEventListener("click", () =>
      excluirLivro(livro)
    );

    tbody.appendChild(tr);
  });
}

// Preenche o formulário com os dados de um livro para edição
function preencherFormulario(livro) {
  $("livro-id").value = livro.id;
  $("titulo").value = livro.titulo || "";
  $("autor").value = livro.autor || "";
  $("anoLancamento").value = livro.anoLancamento ?? "";
  $("numeroPaginas").value = livro.numeroPaginas ?? "";
  $("quantidadeDisponivel").value = livro.quantidadeDisponivel ?? "";
  $("sinopse").value = livro.sinopse || "";

  $("form-titulo").textContent = "Editar Livro";
  $("btn-cancelar").classList.remove("oculto");
  window.scrollTo({ top: 0, behavior: "smooth" });
}

function limparFormulario() {
  $("form-livro").reset();
  $("livro-id").value = "";
  $("form-titulo").textContent = "Cadastrar Livro";
  $("btn-cancelar").classList.add("oculto");
}

async function salvarLivro(evento) {
  evento.preventDefault();

  const id = $("livro-id").value;
  const dados = {
    titulo: $("titulo").value.trim(),
    autor: $("autor").value.trim(),
    anoLancamento: paraNumero($("anoLancamento").value),
    numeroPaginas: paraNumero($("numeroPaginas").value),
    quantidadeDisponivel: paraNumero($("quantidadeDisponivel").value),
    sinopse: $("sinopse").value.trim(),
  };

  try {
    if (id) {
      await apiFetch(`/livro/${id}`, {
        method: "PUT",
        body: JSON.stringify(dados),
      });
      mostrarMensagem("Livro atualizado com sucesso!", "sucesso");
    } else {
      await apiFetch("/livro", {
        method: "POST",
        body: JSON.stringify(dados),
      });
      mostrarMensagem("Livro cadastrado com sucesso!", "sucesso");
    }
    limparFormulario();
    carregarLivros();
  } catch (err) {
    mostrarMensagem(err.message, "erro");
  }
}

async function excluirLivro(livro) {
  if (!confirm(`Excluir o livro "${livro.titulo}"?`)) return;

  try {
    await apiFetch(`/livro/${livro.id}`, { method: "DELETE" });
    mostrarMensagem("Livro removido.", "sucesso");

    // Se o livro excluído era o que estava com comentários abertos, fecha o painel
    if (livroSelecionadoId === livro.id) fecharComentarios();
    carregarLivros();
  } catch (err) {
    mostrarMensagem(err.message, "erro");
  }
}

// =====================================================================
// COMENTÁRIOS
// =====================================================================

async function abrirComentarios(livro) {
  livroSelecionadoId = livro.id;
  $("comentarios-titulo").textContent = `Comentários — ${livro.titulo}`;
  $("painel-comentarios").classList.remove("oculto");
  limparFormularioComentario();
  await carregarComentarios(livro.id);
  $("painel-comentarios").scrollIntoView({ behavior: "smooth" });
}

function fecharComentarios() {
  livroSelecionadoId = null;
  $("painel-comentarios").classList.add("oculto");
  $("lista-comentarios").innerHTML = "";
}

async function carregarComentarios(livroId) {
  try {
    const comentarios = await apiFetch(`/comentario/livro/${livroId}`);
    renderizarComentarios(comentarios || []);
  } catch (err) {
    mostrarMensagem(err.message, "erro");
  }
}

function renderizarComentarios(comentarios) {
  const ul = $("lista-comentarios");

  if (comentarios.length === 0) {
    ul.innerHTML = '<li class="vazio">Nenhum comentário ainda.</li>';
    return;
  }

  ul.innerHTML = "";
  comentarios.forEach((c) => {
    const li = document.createElement("li");
    li.innerHTML = `
      <div class="com-autor">${escapar(c.autor || "Anônimo")}</div>
      <p class="com-texto">${escapar(c.texto || "")}</p>
      <div class="com-acoes">
        <button class="btn btn-secundario btn-pequeno" data-acao="editar">Editar</button>
        <button class="btn btn-perigo btn-pequeno" data-acao="excluir">Excluir</button>
      </div>
    `;
    li.querySelector('[data-acao="editar"]').addEventListener("click", () =>
      preencherFormularioComentario(c)
    );
    li.querySelector('[data-acao="excluir"]').addEventListener("click", () =>
      excluirComentario(c.id)
    );
    ul.appendChild(li);
  });
}

function preencherFormularioComentario(comentario) {
  $("comentario-id").value = comentario.id;
  $("comentario-autor").value = comentario.autor || "";
  $("comentario-texto").value = comentario.texto || "";
  $("btn-cancelar-comentario").classList.remove("oculto");
}

function limparFormularioComentario() {
  $("form-comentario").reset();
  $("comentario-id").value = "";
  $("btn-cancelar-comentario").classList.add("oculto");
}

async function salvarComentario(evento) {
  evento.preventDefault();
  if (!livroSelecionadoId) return;

  const id = $("comentario-id").value;
  const dados = {
    autor: $("comentario-autor").value.trim(),
    texto: $("comentario-texto").value.trim(),
    livro: { id: livroSelecionadoId },
  };

  try {
    if (id) {
      await apiFetch(`/comentario/${id}`, {
        method: "PUT",
        body: JSON.stringify(dados),
      });
      mostrarMensagem("Comentário atualizado!", "sucesso");
    } else {
      await apiFetch("/comentario", {
        method: "POST",
        body: JSON.stringify(dados),
      });
      mostrarMensagem("Comentário adicionado!", "sucesso");
    }
    limparFormularioComentario();
    carregarComentarios(livroSelecionadoId);
  } catch (err) {
    mostrarMensagem(err.message, "erro");
  }
}

async function excluirComentario(id) {
  if (!confirm("Excluir este comentário?")) return;

  try {
    await apiFetch(`/comentario/${id}`, { method: "DELETE" });
    mostrarMensagem("Comentário removido.", "sucesso");
    carregarComentarios(livroSelecionadoId);
  } catch (err) {
    mostrarMensagem(err.message, "erro");
  }
}

// =====================================================================
// Utilitários
// =====================================================================

// Converte string vazia em null; senão devolve número
function paraNumero(valor) {
  if (valor === "" || valor === null || valor === undefined) return null;
  const n = Number(valor);
  return Number.isNaN(n) ? null : n;
}

// Escapa HTML para evitar quebra de layout / injeção
function escapar(texto) {
  const div = document.createElement("div");
  div.textContent = String(texto);
  return div.innerHTML;
}

// =====================================================================
// Inicialização — registra eventos e carrega dados
// =====================================================================
document.addEventListener("DOMContentLoaded", () => {
  $("form-livro").addEventListener("submit", salvarLivro);
  $("btn-cancelar").addEventListener("click", limparFormulario);
  $("btn-recarregar").addEventListener("click", carregarLivros);

  $("form-comentario").addEventListener("submit", salvarComentario);
  $("btn-cancelar-comentario").addEventListener("click", limparFormularioComentario);
  $("btn-fechar-comentarios").addEventListener("click", fecharComentarios);

  carregarLivros();
});
