package com.example.tabs

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.tabs.databinding.FragmentDiceBinding
import kotlin.random.Random

class DiceFragment : Fragment(R.layout.fragment_dice) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentDiceBinding.bind(view)

        var rollCount = 0
        var braceCount = 0

        binding.btnRoll.setOnClickListener {
            val dice1 = Random.nextInt(1, 7)
            val dice2 = Random.nextInt(1, 7)

            binding.ivDice1.setImageResource(diceImage(dice1))
            binding.ivDice2.setImageResource(diceImage(dice2))

            val sum = dice1 + dice2

            if (dice1 == dice2) {
                binding.tvResult.text = "Сумма: $sum\nДубль!"
                binding.braceCount.text = braceCount++.toString()
                binding.braceCount.text = "Дублей: $braceCount"
            } else {
                binding.tvResult.text = "Сумма: $sum"
                binding.rollCount.text = rollCount++.toString()
                binding.rollCount.text = "Бросков: $rollCount"
            }
        }
    }

    private fun diceImage(value: Int): Int {
        return when (value) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
    }
}