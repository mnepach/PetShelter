package com.example.petshelter.data

import com.example.petshelter.R

data class Pet(
    val id: Int,
    val name: String,
    val age: Int,
    val type: String,
    val breed: String,
    val imageRes: Int,
    val story: String,
    val isReserved: Boolean = false
)

val pets = listOf(
    Pet(
        id = 1,
        name = "Барсик",
        age = 3,
        type = "Кот",
        breed = "Дворовый",
        imageRes = R.drawable.pet_cat_1,
        story = "Барсик был найден на улице зимой. Очень ласковый и игривый кот, любит сидеть на коленях и мурлыкать. Хорошо ладит с детьми."
    ),
    Pet(
        id = 2,
        name = "Рекс",
        age = 2,
        type = "Собака",
        breed = "Лабрадор",
        imageRes = R.drawable.pet_dog_1,
        story = "Рекс — энергичный и дружелюбный пес. Любит долгие прогулки и игры с мячом. Отлично подходит для активной семьи."
    ),
    Pet(
        id = 3,
        name = "Мурка",
        age = 1,
        type = "Кошка",
        breed = "Сиамская",
        imageRes = R.drawable.pet_cat_2,
        story = "Мурка — молодая и любопытная кошечка. Очень общительная, любит внимание. Идеальна для квартиры."
    ),
    Pet(
        id = 4,
        name = "Бобик",
        age = 5,
        type = "Собака",
        breed = "Овчарка",
        imageRes = R.drawable.pet_dog_2,
        story = "Бобик — верный и умный пес. Прошел базовую дрессировку, отличный охранник. Нуждается в опытном хозяине."
    ),
    Pet(
        id = 5,
        name = "Снежок",
        age = 4,
        type = "Кот",
        breed = "Персидский",
        imageRes = R.drawable.pet_cat_3,
        story = "Снежок — спокойный и благородный кот. Любит тишину и комфорт. Требует регулярного ухода за шерстью."
    ),
    Pet(
        id = 6,
        name = "Джек",
        age = 1,
        type = "Собака",
        breed = "Джек-рассел терьер",
        imageRes = R.drawable.pet_dog_3,
        story = "Джек — маленький, но очень активный щенок. Любит играть и исследовать мир. Подойдет для семьи с детьми."
    )
)