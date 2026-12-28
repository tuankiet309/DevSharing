#!/usr/bin/env sh
# Generates the RSA key pair identity-service uses to sign JWTs.
# Usage: ./scripts/generate-jwt-keys.sh [output-dir]   (default: <identity-service>/keys)
set -eu

KEY_DIR="${1:-$(dirname "$0")/../keys}"
PRIVATE_KEY="$KEY_DIR/private_key.pem"
PUBLIC_KEY="$KEY_DIR/public_key.pem"

if [ -e "$PRIVATE_KEY" ] || [ -e "$PUBLIC_KEY" ]; then
  echo "Keys already exist in $KEY_DIR." >&2
  echo "Delete them first to rotate - every token signed with the old key stops working." >&2
  exit 1
fi

mkdir -p "$KEY_DIR"

# PKCS#8 private key ("BEGIN PRIVATE KEY"), the format Java can read directly
openssl genpkey -algorithm RSA -pkeyopt rsa_keygen_bits:2048 -out "$PRIVATE_KEY"

# X.509 public key ("BEGIN PUBLIC KEY"), derived from the private key
openssl pkey -in "$PRIVATE_KEY" -pubout -out "$PUBLIC_KEY"

chmod 600 "$PRIVATE_KEY"

echo "Generated:"
echo "  $PRIVATE_KEY  (secret - never commit)"
echo "  $PUBLIC_KEY"
