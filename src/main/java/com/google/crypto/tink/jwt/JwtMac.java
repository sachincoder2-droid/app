package com.google.crypto.tink.jwt;

/* JADX INFO: loaded from: classes2.dex */
public interface JwtMac {
    String computeMacAndEncode(RawJwt rawJwt);

    VerifiedJwt verifyMacAndDecode(String str, JwtValidator jwtValidator);
}
