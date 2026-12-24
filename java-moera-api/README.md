# Moera Node API generator

The generator uses [uv](https://docs.astral.sh/uv/) and Python 3.11 or newer.
The launcher automatically creates or updates `.venv` from `uv.lock`.

With `moeraorg.github.io` checked out next to `java-moeralib`, run the following
command from the root of `java-moeralib`.

```sh
./java-moera-api/java-moera-api \
    ../moeraorg.github.io/_data/node_api.yml \
    ../moeraorg.github.io/_data/node_api_fingerprints.yml \
    ../moeraorg.github.io/_data/notifications.yml \
    src/main/java/org/moera/lib
```

Paths are relative to the working directory. The output directory defaults to
the working directory and must already contain `node/types/notifications/`.

After changing dependencies in `pyproject.toml`, run `uv lock` and
`uv sync --locked` in `java-moera-api/`. Commit `uv.lock` with `pyproject.toml`.
