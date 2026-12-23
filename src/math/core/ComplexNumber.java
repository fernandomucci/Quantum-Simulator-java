package math.core;
public class ComplexNumber
{
    // final because the number must be immutable
    private final double real;
    private final double imag;

    // Constructor (Cartesian Form)
    public ComplexNumber(double real, double imag)
    {
        this.real = real;
        this.imag = imag;
    }

    // Static constructor for Polar Form
    public static ComplexNumber fromPolar(double ro, double angleRadians)
    {
        double r = Math.abs(ro) * Math.cos(angleRadians + (ro < 0 ? Math.PI : 0));
        double i = Math.abs(ro) * Math.sin(angleRadians + (ro < 0 ? Math.PI : 0));

        // Rounds down to 0 any microscopic Java residue (below 10^-10)
        if (Math.abs(r) < 1e-10) r = 0.0;
        if (Math.abs(i) < 1e-10) i = 0.0;

        return new ComplexNumber(r, i);
    }


    // GETTERS

    public double getReal()
    {
        return this.real;
    }

    public double getImag()
    {
        return this.imag;
    }


    // OPERATIONS

    public ComplexNumber add(ComplexNumber other)
    {
        return new ComplexNumber(this.real + other.real, this.imag + other.imag);
    }

    public ComplexNumber subtract(ComplexNumber other)
    {
        return new ComplexNumber(this.real - other.real, this.imag - other.imag);
    }

    public ComplexNumber multiply(ComplexNumber other)
    {
        double newReal = (this.real * other.real) - (this.imag * other.imag);
        double newImag = (this.real * other.imag) + (this.imag * other.real);
        return new ComplexNumber(newReal, newImag);
    }

    public ComplexNumber divide(ComplexNumber other)
    {
        
        if (other.real == 0 && other.imag == 0)
        {
            throw new ArithmeticException("Division by zero in complex numbers.");
        }
        
        double den = other.real * other.real + other.imag * other.imag;

        double newReal = (this.real * other.real + this.imag * other.imag) / den;
        double newImag = (this.imag * other.real - this.real * other.imag) / den;
        
        return new ComplexNumber(newReal, newImag);
    }

    public double modulus()
    {
        return Math.sqrt(this.real * this.real + this.imag * this.imag);
    }

    public ComplexNumber conjugate()
    {
        return new ComplexNumber(this.real, -this.imag);
    }

    public double[] toPolar()
    {
        double modulus = this.modulus();
        double angle = Math.atan2(this.imag, this.real); // In radians
        return new double[]{modulus, angle};
    }

    private static boolean isWholeNumber(double value)
    {
        return !Double.isInfinite(value) && value == Math.floor(value);
    }


    // FORMATTING

   @Override
    public String toString()
    {
        // Hides floating point residue (display only, the stored value is untouched)
        double re = Math.abs(this.real) < 1e-10 ? 0 : this.real;
        double im = Math.abs(this.imag) < 1e-10 ? 0 : this.imag;

        String realStr = isWholeNumber(re) ? String.format("%d", (long) re) : String.format("%.2f", re);
        String imagStr = isWholeNumber(Math.abs(im)) ? String.format("%d", (long) Math.abs(im)) : String.format("%.2f", Math.abs(im));

        if (re == 0 && im == 0) return "0";
        if (re == 0) return (im < 0 ? "-" : "") + imagStr + "i";
        if (im == 0) return realStr;

        String sign = (im > 0) ? " + " : " - ";
        return realStr + sign + imagStr + "i";
    }
}