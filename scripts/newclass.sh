#!/data/data/com.termux/files/usr/bin/bash

# Script para criar novas classes Java no projeto LibGDX
# Uso: newclass NomeDaClasse
#      newclass package.NomeDaClasse
#      newclass package.subpackage.NomeDaClasse

if [ -z "$1" ]; then
    echo "❌ Erro: Você precisa especificar o nome da classe"
    echo ""
    echo "📖 Uso:"
    echo "  newclass NomeDaClasse"
    echo "  newclass entities.Player"
    echo "  newclass ui.screens.GameScreen"
    echo ""
    exit 1
fi

# Diretório base do código Java
BASE_DIR="$HOME/libgdxandroid/core/src/main/java/com/vale/libgdxandroid"
BASE_PACKAGE="com.vale.libgdxandroid"

# Separar o input em package e classe
INPUT="$1"

# Extrair o nome da classe (última parte após o último ponto)
if [[ "$INPUT" == *.* ]]; then
    CLASS_NAME="${INPUT##*.}"
    PACKAGE_PATH="${INPUT%.*}"
else
    CLASS_NAME="$INPUT"
    PACKAGE_PATH=""
fi

# Se não há package, usar a raiz
if [ -z "$PACKAGE_PATH" ]; then
    TARGET_DIR="$BASE_DIR"
    FULL_PACKAGE="$BASE_PACKAGE"
    FILE_PATH="$TARGET_DIR/$CLASS_NAME.java"
else
    # Converter pontos em barras para o caminho do diretório
    PACKAGE_PATH=$(echo "$PACKAGE_PATH" | tr '.' '/')
    TARGET_DIR="$BASE_DIR/$PACKAGE_PATH"
    FULL_PACKAGE="$BASE_PACKAGE.$PACKAGE_PATH"
    FULL_PACKAGE=$(echo "$FULL_PACKAGE" | tr '/' '.')
    FILE_PATH="$TARGET_DIR/$CLASS_NAME.java"
fi

# Verificar se o arquivo já existe
if [ -f "$FILE_PATH" ]; then
    echo "⚠️  Arquivo já existe: $FILE_PATH"
    read -p "Deseja abrir no nvim? (s/n): " RESPONSE
    if [ "$RESPONSE" = "s" ] || [ "$RESPONSE" = "S" ]; then
        nvim "$FILE_PATH"
    fi
    exit 0
fi

# Criar o diretório se não existir
mkdir -p "$TARGET_DIR"

# Criar o arquivo com o template
cat > "$FILE_PATH" << EOF
package $FULL_PACKAGE;

public class $CLASS_NAME {

}
EOF

echo "✅ Classe criada com sucesso!"
echo ""
echo "📁 Arquivo: $FILE_PATH"
echo "📦 Package: $FULL_PACKAGE"
echo ""
read -p "Deseja abrir no nvim? (s/n): " RESPONSE

if [ "$RESPONSE" = "s" ] || [ "$RESPONSE" = "S" ]; then
    nvim "$FILE_PATH"
fi
