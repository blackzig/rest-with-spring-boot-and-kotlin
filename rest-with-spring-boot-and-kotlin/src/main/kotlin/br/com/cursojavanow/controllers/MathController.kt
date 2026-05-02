package br.com.cursojavanow.controllers

import br.com.cursojavanow.services.MathService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class MathController(
    private val mathService: MathService
) {

    @GetMapping("/sum/{numberOne}/{numberTwo}")
    fun sum(
        @PathVariable(value = "numberOne") numberOne: String,
        @PathVariable(value = "numberTwo") numberTwo: String
    ): Double = mathService.sum(numberOne, numberTwo)

    @GetMapping("/subtraction/{numberOne}/{numberTwo}")
    fun subtraction(
        @PathVariable(value = "numberOne") numberOne: String,
        @PathVariable(value = "numberTwo") numberTwo: String
    ): Double = mathService.subtraction(numberOne, numberTwo)

    @GetMapping("/multiplication/{numberOne}/{numberTwo}")
    fun multiplication(
        @PathVariable(value = "numberOne") numberOne: String,
        @PathVariable(value = "numberTwo") numberTwo: String
    ): Double = mathService.multiplication(numberOne, numberTwo)

    @GetMapping("/division/{numberOne}/{numberTwo}")
    fun division(
        @PathVariable(value = "numberOne") numberOne: String,
        @PathVariable(value = "numberTwo") numberTwo: String
    ): Double = mathService.division(numberOne, numberTwo)

    @GetMapping("/mean/{numberOne}/{numberTwo}")
    fun mean(
        @PathVariable(value = "numberOne") numberOne: String,
        @PathVariable(value = "numberTwo") numberTwo: String
    ): Double = mathService.mean(numberOne, numberTwo)

    @GetMapping("/squareRoot/{number}")
    fun squareRoot(
        @PathVariable(value = "number") number: String
    ): Double = mathService.squareRoot(number)
}
