package com.asis.listingapp.data.mapper

import com.asis.listingapp.data.remote.dto.CharacterDto
import com.asis.listingapp.domain.model.Character

fun CharacterDto.toCharacter(): Character{
    return Character(
        id=id,
        name=name,
        imageUrl=image,
        status=status,
        species=species,
        gender=gender,
        originName=origin.name,
        locationName=location.name
    )
}

fun List<CharacterDto>.toCharacterList():List<Character>{
    return map{it.toCharacter() }
}
