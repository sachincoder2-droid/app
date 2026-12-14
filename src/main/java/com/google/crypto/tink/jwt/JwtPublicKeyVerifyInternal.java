package com.google.crypto.tink.jwt;

import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface JwtPublicKeyVerifyInternal {
    VerifiedJwt verifyAndDecodeWithKid(String str, JwtValidator jwtValidator, Optional<String> optional);
}
