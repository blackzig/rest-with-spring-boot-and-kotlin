package br.com.cursojavanow.services

import br.com.cursojavanow.exceptions.UnsupportedMathOperationException
import br.com.cursojavanow.utils.NumberUtils
import org.springframework.stereotype.Service
import kotlin.math.sqrt

@Service
class MathService {

    fun sum(numberOne: String, numberTwo: String): Double {
        val (firstNumber, secondNumber) = validateAndConvert(numberOne, numberTwo)
        return firstNumber + secondNumber
    }

    fun subtraction(numberOne: String, numberTwo: String): Double {
        val (firstNumber, secondNumber) = validateAndConvert(numberOne, numberTwo)
        return firstNumber - secondNumber
    }

    fun multiplication(numberOne: String, numberTwo: String): Double {
        val (firstNumber, secondNumber) = validateAndConvert(numberOne, numberTwo)
        return firstNumber * secondNumber
    }

    fun division(numberOne: String, numberTwo: String): Double {
        val (firstNumber, secondNumber) = validateAndConvert(numberOne, numberTwo)

        if (secondNumber == 0.0) {
            throw UnsupportedMathOperationException("Please set a non-zero divisor!")
        }

        return firstNumber / secondNumber
    }

    fun mean(numberOne: String, numberTwo: String): Double {
        val (firstNumber, secondNumber) = validateAndConvert(numberOne, numberTwo)
        return (firstNumber + secondNumber) / 2
    }

    fun squareRoot(number: String): Double = sqrt(validateAndConvert(number))

    private fun validateAndConvert(number: String): Double {
        if (!NumberUtils.isNumeric(number)) {
            throw UnsupportedMathOperationException("Please set a numeric value!")
        }

        return NumberUtils.convertToDouble(number)
    }

    private fun validateAndConvert(numberOne: String, numberTwo: String): Pair<Double, Double> {
        val firstNumber = validateAndConvert(numberOne)
        val secondNumber = validateAndConvert(numberTwo)
        return Pair(firstNumber, secondNumber)
    }
}
