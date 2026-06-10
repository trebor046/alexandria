// Servidor estatico minimo (Node nativo, sem dependencias) para o Web-client.
// Uso: node server.js  ->  http://localhost:3000
const http = require("http");
const fs = require("fs");
const path = require("path");

const PORT = 3000;
const ROOT = __dirname;
const TIPOS = {
  ".html": "text/html; charset=utf-8",
  ".css": "text/css; charset=utf-8",
  ".js": "application/javascript; charset=utf-8",
  ".json": "application/json; charset=utf-8",
  ".ico": "image/x-icon",
};

http
  .createServer((req, res) => {
    let rel = decodeURIComponent(req.url.split("?")[0]);
    if (rel === "/") rel = "/index.html";
    const arquivo = path.join(ROOT, rel);

    // Evita path traversal
    if (!arquivo.startsWith(ROOT)) {
      res.writeHead(403);
      return res.end("403");
    }

    fs.readFile(arquivo, (err, dados) => {
      if (err) {
        res.writeHead(404, { "Content-Type": "text/plain; charset=utf-8" });
        return res.end("404 - nao encontrado: " + rel);
      }
      const tipo = TIPOS[path.extname(arquivo)] || "application/octet-stream";
      res.writeHead(200, { "Content-Type": tipo });
      res.end(dados);
    });
  })
  .listen(PORT, () => {
    console.log(`Web-client servindo em http://localhost:${PORT}`);
  });
