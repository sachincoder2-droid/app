package com.google.crypto.tink.jwt;

import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
interface JwtMacInternal {
    String computeMacAndEncodeWithKid(RawJwt rawJwt, Optional<String> optional);

    VerifiedJwt verifyMacAndDecodeWithKid(String str, JwtValidator jwtValidator, Optional<String> optional);
}
