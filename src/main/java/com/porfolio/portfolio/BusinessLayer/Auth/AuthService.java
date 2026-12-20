package com.porfolio.portfolio.BusinessLayer.Auth;

import com.porfolio.portfolio.PresentationLayer.Auth.LoginRequestModel;
import com.porfolio.portfolio.PresentationLayer.Auth.LoginResponseModel;

public interface AuthService {
    LoginResponseModel login(LoginRequestModel requestModel);

}
