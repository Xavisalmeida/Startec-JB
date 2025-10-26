// Adicionar evento de envio do formulário
document.querySelector('form').addEventListener('submit', (e) => {
  e.preventDefault();
  const nome = document.querySelector('input[name="nome"]').value;
  const email = document.querySelector('input[name="email"]').value;
  const mensagem = document.querySelector('textarea[name="mensagem"]').value;
  
  // Enviar os dados para o servidor ou fazer algo com eles
  console.log(`Nome: ${nome}, E-mail: ${email}, Mensagem: ${mensagem}`);
});