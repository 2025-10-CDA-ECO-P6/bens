#!/usr/bin/env bash
# Déduit les modules Maven BENS touchés par un diff Git.

set -euo pipefail

repo_root="$(git rev-parse --show-toplevel)"
cd "$repo_root"

if [[ $# -eq 1 ]]; then
  diff_args=("$1")
elif [[ $# -eq 2 ]]; then
  diff_args=("$1" "$2")
else
  echo "Usage: $0 <rev-range> | $0 <base> <head>" >&2
  exit 1
fi

mapfile -t files < <(git diff --name-only --diff-filter=ACMRT "${diff_args[@]}" 2>/dev/null || true)

declare -A seen=()
modules=()
full=false

add_module() {
  local m="$1"
  [[ -n "$m" ]] || return
  [[ -z "${seen[$m]:-}" ]] || return 0
  seen[$m]=1
  modules+=("$m")
}

for file in "${files[@]}"; do
  [[ -n "$file" ]] || continue
  case "$file" in
    Bens/pom.xml | Bens/mvnw | Bens/mvnw.cmd | Bens/.mvn/*)
      full=true
      ;;
    .github/workflows/* | Bens/scripts/ci/*)
      full=true
      ;;
    Bens/bens-domain/*)
      add_module "bens-domain"
      ;;
    Bens/bens-application/*)
      add_module "bens-application"
      ;;
    Bens/bens-infrastructure/*)
      add_module "bens-infrastructure"
      ;;
    Bens/bens-partner-api/*)
      add_module "bens-partner-api"
      ;;
    Bens/bens-dashboard-api/*)
      add_module "bens-dashboard-api"
      ;;
    Bens/bens-core-app/*)
      add_module "bens-core-app"
      ;;
    Bens/docs/* | Bens/README.md | Bens/.env.example | Bens/docker-compose.yml | Bens/benslogo.png)
      : # hors build Maven
      ;;
    Bens/*)
      full=true
      ;;
  esac
done

if $full; then
  echo "mode=full"
  echo "modules="
  exit 0
fi

if [[ ${#modules[@]} -eq 0 ]]; then
  echo "mode=none"
  echo "modules="
  exit 0
fi

IFS=,
echo "mode=affected"
echo "modules=${modules[*]}"