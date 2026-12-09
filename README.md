# Proffy Mobile: Esqueci minha senha

**Nome:** <Ana Caroline Batista Diasgit remote -v>
**Turma:** 6º período, Sistemas de Informação

A validação do e-mail fica no utilitário `EmailValidator`, que usa `Patterns.EMAIL_ADDRESS` depois de remover espaços com `trim()`. Na `ForgotPasswordActivity`, um `addTextChangedListener` no campo valida a cada digitação: mostra o erro no `TextInputLayout` quando o formato é inválido e habilita o botão (verde, "Enviar") somente quando o e-mail é válido; caso contrário o botão fica cinza, desabilitado, com o texto "Entrar". Ao tocar em "Enviar", a navegação para a `FinallyActivity` é feita por uma `Intent` explícita, enviando por `putExtra` o título, o subtítulo e o texto do botão. Em "Voltar ao login", a `FinallyActivity` abre o login com os flags `FLAG_ACTIVITY_NEW_TASK` e `FLAG_ACTIVITY_CLEAR_TASK`, limpando a pilha de navegação.