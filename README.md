# LPL Compiler Coursework

This project is a full compiler toolchain for **LPL**, a small imperative teaching language used in the IN2029 Language Processors course. It parses `.lpl` programs, performs type checking, and emits executable assembly for the course's **Stack Machine (SSM)** interpreter. The repo also contains an extensive test harness with thousands of curated fixtures that validate the parser, compiler, and type checker.

## Repository Layout

| Path | Description |
| --- | --- |
| `src/parse` | Hand-written recursive-descent parser that consumes the SBNF grammar (`data/LPL-A.sbnf`) and produces an Abstract Syntax Tree (AST). |
| `src/ast` | AST node hierarchy plus utilities for code emission (`AST.emit`) and pretty-printing. Each node knows how to compile itself to SSM instructions. |
| `src/compile` | `LPLCompiler` CLI driver, global `SymbolTable`, and shared `StaticAnalysisException`. |
| `src/staticanalysis` | Visitor-based type checker that walks the AST to enforce semantic rules before code generation. |
| `src/test` | JUnit 5 suites that parse/compile/type-check thousands of valid and “mutant” inputs stored under `data/tests`. |
| `data/` | LPL grammar definitions and categorized test programs for parser, compiler, and type-checker validation. |

## Key Features

- **Recursive-descent parser** built directly from the course grammar, supporting arrays, control flow (`if`, `while`, `switch`), procedure/function signatures, and expression operators.
- **Typed AST** where every expression/statement node implements its own `compile(SymbolTable)` method, emitting stack-machine instructions (e.g., arithmetic ops, branching, switch dispatch, array length).
- **Symbol management** for globals and auto-generated labels, including duplicate detection and safe fresh-name generation for code blocks.
- **Static type checker** powered by the visitor pattern to reject programs with undeclared identifiers, invalid array usage, or mismatched types before code emission.
- **Executable pipeline** that can parse → compile → assemble → execute on the SSM interpreter, enabling black-box verification of end-to-end behavior.
- **JUnit regression suite** that leverages paired `.lpl`/`.mutant` fixtures to ensure valid programs succeed and intentionally broken programs fail at the right compilation stage.

## Usage

All commands assume you are in the project root and have the course-provided `stackmachine` and `sbnf` libraries on the classpath.

### Compile an LPL program to SSM assembly

```bash
# Compile source.lpl to output.ssma
java compile.LPLCompiler data/tests/compiler/A/if1.lpl out.ssma
```

The compiler parses `source.lpl`, emits SSM code via the AST, and writes the assembly to `out.ssma`. You can then assemble and run it with the provided stack machine tools:

```bash
java stackmachine.assembler.Assembler out.ssma out.ssm
java stackmachine.machine.SSM out.ssm
```

### Pretty-print or sanity-check parsing

```bash
java parse.LPLParser data/tests/parser/A/test_20_2.LPL-A
```

### Run the static type checker directly

```bash
java staticanalysis.LPLTypeChecker data/tests/compiler/B/fac.lpl
```

### Execute the built-in regression tests

The tests rely on JUnit 5 (org.junit.jupiter:junit-jupiter:5.9.3). From IntelliJ or your preferred IDE, run the following test classes:

- `test.LPLParserTest`
- `test.LPLCompilerTest`
- `test.LPLTypeCheckerTest`

Each test suite iterates over the fixtures under `data/tests/parser` or `data/tests/compiler`, automatically running the mutant negative cases as well.

## Development Notes

- The parser currently records function/procedure bodies but code generation for user-defined routines (`StmMethodCall`, `ExpCall`) and multidimensional arrays (`ExpArrayAccess`) is left as an extension point.
- `AST.write` writes UTF-8 SSM assembly files; all emitted instructions are buffered until writing occurs, so remember to call it after `Program.compile()`.
- The project was structured for IntelliJ (`CourseworkPart2.iml`), but any Java build tool can compile it as long as the sbnf and stackmachine libraries are available.

## License

This coursework derives from the IN2029 Language Processors module. Please respect your institution’s academic policies when reusing or referencing this code.
