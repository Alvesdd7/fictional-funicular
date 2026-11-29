# DrivePilot One 7
Flutter + Riverpod + Kotlin. Projeto fonte, não APK compilado.

## Gerar APK no GitHub pelo celular
1. Crie um repositório privado no GitHub. Extraia o ZIP e envie todos os arquivos e pastas, incluindo .github/workflows/android.yml. Se o upload móvel não aceitar pastas, use um computador ou GitHub Codespaces.
2. Abra Actions > Build Android APK > Run workflow (ou aguarde o build disparado pelo push).
3. Abra a execução verde e baixe DrivePilot-APK em Artifacts. Extraia app-debug.apk e envie ao Android.
4. No Android, permita instalar aplicativos desconhecidos apenas para o aplicativo usado para abrir o APK. Desative a permissão depois.
5. Abra DrivePilot, configure a garagem, salve e ative a leitura experimental. Nas configurações de acessibilidade, habilite DrivePilot. Alguns Androids bloqueiam configurações restritas de apps instalados externamente; não desative proteções se não confiar no arquivo.

## Limitações
Overlay experimental: somente ofertas com um preço, duas distâncias e dois tempos reconhecíveis. Não aceita corridas. Não lê notificações. Google Maps externo; registros de cidade locais. Não testado em Android. Valores são estimativas, não lucro contábil. Registre apenas corridas concluídas e use com o carro estacionado. O APK debug é para testes pessoais, não distribuição comercial. Atualizações debug de builds diferentes podem exigir reinstalação e perder dados locais.
