package com.myapplication.app.features.profile.data.repository

import com.myapplication.app.features.github.domain.model.UrlPath
import com.myapplication.app.features.login.domain.model.Email
import com.myapplication.app.features.profile.domain.model.ProfileModel
import com.myapplication.app.features.profile.domain.model.vo.Cellphone
import com.myapplication.app.features.profile.domain.model.vo.Name
import com.myapplication.app.features.profile.domain.model.vo.Summary
import com.myapplication.app.features.profile.domain.repository.IProfileRepository

class ProfileRepository: IProfileRepository {
    override fun fetchData(): Result<ProfileModel> {
        return Result.success(
            ProfileModel(
                name = Name.create("Santiago Saavedra Lopez"),
                email = Email.create("santiago.saavedra@ucb.edu.bo"),
                cellphone = Cellphone("+591 69503355"),
                pathUrl = UrlPath("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS2wpbNFBViXdsf7p2wHmeNNyuaNw8wgnLc2A&s"),
                summary = Summary.create("Estudiante de la Universidad Catolica Boliviana. Carrera de Ingenieria de Sistemas.")
            )
        )
    }
}