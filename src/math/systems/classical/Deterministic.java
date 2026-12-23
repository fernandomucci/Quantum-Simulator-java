package math.systems.classical;

import math.core.ComplexNumber;
import math.linear.impl.ComplexMatrices;

public class Deterministic
{
    /**
     * Every vertex must have exactly one outgoing edge (book, section 3.1),
     * so each column must contain exactly one 1 and the rest 0.
     */
    public boolean isDeterministic(ComplexMatrices m)
    {
        if (m.getRows() != m.getCols())
        {
            return false;
        } 

        for (int j = 0; j < m.getCols(); j++)
        {
            int ones = 0;
            for (int i = 0; i < m.getRows(); i++)
            {
                ComplexNumber e = m.getElement(i, j);
                if (e.getImag() != 0 || (e.getReal() != 0 && e.getReal() != 1)) return false;
                if (e.getReal() == 1) ones++;
            }
            if (ones != 1) return false;
        }
    
        return true;
    }

    public ComplexMatrices mByState(ComplexMatrices M, ComplexMatrices stateX)
    {
        ComplexMatrices stateY = M.matrixMultiplication(stateX);

        return stateY;
    }

    public ComplexMatrices multipleStepDynamics(ComplexMatrices M, int timeStep, ComplexMatrices stateX)
    {
         if (timeStep < 0)
        {
            throw new IllegalArgumentException("Time step cannot be negative.");
        }

        ComplexMatrices mStep = ComplexMatrices.createIdentity(M.getRows()); 

        for(int i = 0; i < timeStep; i++)
        {
            mStep = mStep.matrixMultiplication(M);
        }

        ComplexMatrices stateY = mByState(mStep, stateX);

        return stateY;
    }
}
