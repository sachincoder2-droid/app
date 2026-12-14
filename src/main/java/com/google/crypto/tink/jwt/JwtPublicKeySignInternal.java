package com.google.crypto.tink.jwt;

import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface JwtPublicKeySignInternal {
    String signAndEncodeWithKid(RawJwt rawJwt, Optional<String> optional);
}
