package com.google.crypto.tink.jwt;

/* JADX INFO: loaded from: classes2.dex */
public interface JwtPublicKeyVerify {
    VerifiedJwt verifyAndDecode(String str, JwtValidator jwtValidator);
}
