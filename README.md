# Quantum Simulator in Java

A quantum computing simulator built from scratch in plain Java, with no math libraries. It follows the book *Quantum Computing for Computer Scientists* (Noson S. Yanofsky and Mirco A. Mannucci), turning each programming drill into a piece of the simulator.

It currently covers chapters 1 to 3: complex numbers, complex linear algebra, and the step from classical to quantum systems. Quantum gates, circuits and algorithms come next.

## Example: the double-slit experiment

A photon passes through two slits and can reach five targets. Two paths lead to target 2, and their amplitudes cancel out:

```
Interference analysis:
Target [2]: destructive interference (classical 0.33 -> quantum 0.00)
```

A classical bullet would hit that target 33% of the time. The photon never does. To see it, choose `[1] Binary Option`, then `[9] Quantum Multi-Slit Experiment`.

## Features

**Complex numbers**
- Addition, subtraction, multiplication, division, modulus and conjugate
- Conversion between Cartesian and polar forms
- Input as expressions: `2+3i`, `1/sqrt(2)`, `(-1+i)/sqrt(6)`

**Linear algebra**
- Vector and matrix operations, transpose, conjugate, adjoint (dagger) and trace
- Inner product, norm, distance, angle, orthogonality and orthonormality
- Hermitian and unitary checks
- Tensor product

**Systems**
- Deterministic: marbles moving on a graph
- Probabilistic: stochastic matrices and the multi-slit experiment with bullets
- Quantum: unitary evolution, measurement probabilities and the multi-slit experiment with interference detection

## Running

Requires JDK 17 or newer.

```bash
git clone https://github.com/fernandomucci/Quantum-Simulator-java.git
cd Quantum-Simulator-java
javac -d out -encoding UTF-8 -sourcepath src src/ui/ComplexCalculator.java
java -cp out ui.ComplexCalculator
```

## Project structure

```
src/
├── math/
│   ├── core/        complex numbers
│   ├── linear/      vectors, matrices, inner product, tensor product
│   └── systems/     deterministic, probabilistic and quantum systems
└── ui/
    ├── input/       expression parser and input validation
    └── menu/        terminal menus
```

The `math` package does not read input or print anything, so it can be reused behind another interface.

## Roadmap

- [x] Chapter 1: complex numbers
- [x] Chapter 2: complex vector spaces
- [x] Chapter 3: from classical to quantum systems
- [ ] Chapter 4: observables, measurement and dynamics
- [ ] Chapter 5: qubits, quantum gates and circuits
- [ ] Chapter 6: quantum algorithms (Deutsch, Deutsch-Jozsa, Grover)
- [ ] Web interface that shows the matrices behind each step of a circuit
- [ ] Ising model simulation

## Reference

Yanofsky, N. S., and Mannucci, M. A. *Quantum Computing for Computer Scientists*. Cambridge University Press, 2008.

## License

MIT. See [LICENSE](LICENSE).