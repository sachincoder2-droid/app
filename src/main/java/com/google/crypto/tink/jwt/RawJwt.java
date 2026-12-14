package com.google.crypto.tink.jwt;

import defpackage.AbstractC6079mb1;
import defpackage.BE0;
import defpackage.C8664wE0;
import defpackage.DE0;
import defpackage.EE0;
import defpackage.FE0;
import defpackage.GE0;
import defpackage.WN0;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class RawJwt {
    private static final long MAX_TIMESTAMP_VALUE = 253402300799L;
    private final EE0 payload;
    private final Optional<String> typeHeader;

    public static final class Builder {
        private final EE0 payload;
        private Optional<String> typeHeader;
        private boolean withoutExpiration;

        private void setTimestampClaim(String str, Instant instant) {
            long epochSecond = instant.getEpochSecond();
            if (epochSecond > RawJwt.MAX_TIMESTAMP_VALUE || epochSecond < 0) {
                throw new IllegalArgumentException(AbstractC6079mb1.e("timestamp of claim ", str, " is out of range"));
            }
            this.payload.m(str, new GE0(Long.valueOf(epochSecond)));
        }

        public Builder addAudience(String str) {
            C8664wE0 c8664wE0;
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            if (this.payload.O.containsKey("aud")) {
                BE0 be0Q = this.payload.q("aud");
                be0Q.getClass();
                if (!(be0Q instanceof C8664wE0)) {
                    throw new IllegalArgumentException("addAudience can't be used together with setAudience");
                }
                c8664wE0 = be0Q.g();
            } else {
                c8664wE0 = new C8664wE0();
            }
            c8664wE0.n(str);
            this.payload.m("aud", c8664wE0);
            return this;
        }

        public Builder addBooleanClaim(String str, boolean z) {
            JwtNames.validate(str);
            this.payload.m(str, new GE0(Boolean.valueOf(z)));
            return this;
        }

        public Builder addJsonArrayClaim(String str, String str2) {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJsonArray(str2));
            return this;
        }

        public Builder addJsonObjectClaim(String str, String str2) {
            JwtNames.validate(str);
            this.payload.m(str, JsonUtil.parseJson(str2));
            return this;
        }

        public Builder addNullClaim(String str) {
            JwtNames.validate(str);
            this.payload.m(str, DE0.O);
            return this;
        }

        public Builder addNumberClaim(String str, double d) {
            JwtNames.validate(str);
            this.payload.m(str, new GE0(Double.valueOf(d)));
            return this;
        }

        public Builder addStringClaim(String str, String str2) {
            if (!JsonUtil.isValidString(str2)) {
                throw new IllegalArgumentException();
            }
            JwtNames.validate(str);
            this.payload.m(str, new GE0(str2));
            return this;
        }

        public RawJwt build() {
            return new RawJwt(this);
        }

        public Builder setAudience(String str) {
            if (this.payload.O.containsKey("aud")) {
                BE0 be0Q = this.payload.q("aud");
                be0Q.getClass();
                if (be0Q instanceof C8664wE0) {
                    throw new IllegalArgumentException("setAudience can't be used together with setAudiences or addAudience");
                }
            }
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException("invalid string");
            }
            this.payload.m("aud", new GE0(str));
            return this;
        }

        public Builder setAudiences(List<String> list) {
            if (this.payload.O.containsKey("aud")) {
                BE0 be0Q = this.payload.q("aud");
                be0Q.getClass();
                if (!(be0Q instanceof C8664wE0)) {
                    throw new IllegalArgumentException("setAudiences can't be used together with setAudience");
                }
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("audiences must not be empty");
            }
            C8664wE0 c8664wE0 = new C8664wE0();
            for (String str : list) {
                if (!JsonUtil.isValidString(str)) {
                    throw new IllegalArgumentException("invalid string");
                }
                c8664wE0.n(str);
            }
            this.payload.m("aud", c8664wE0);
            return this;
        }

        public Builder setExpiration(Instant instant) {
            setTimestampClaim("exp", instant);
            return this;
        }

        public Builder setIssuedAt(Instant instant) {
            setTimestampClaim("iat", instant);
            return this;
        }

        public Builder setIssuer(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("iss", new GE0(str));
            return this;
        }

        public Builder setJwtId(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("jti", new GE0(str));
            return this;
        }

        public Builder setNotBefore(Instant instant) {
            setTimestampClaim("nbf", instant);
            return this;
        }

        public Builder setSubject(String str) {
            if (!JsonUtil.isValidString(str)) {
                throw new IllegalArgumentException();
            }
            this.payload.m("sub", new GE0(str));
            return this;
        }

        public Builder setTypeHeader(String str) {
            this.typeHeader = Optional.of(str);
            return this;
        }

        public Builder withoutExpiration() {
            this.withoutExpiration = true;
            return this;
        }

        private Builder() {
            this.typeHeader = Optional.empty();
            this.withoutExpiration = false;
            this.payload = new EE0();
        }
    }

    public static RawJwt fromJsonPayload(Optional<String> optional, String str) {
        return new RawJwt(optional, str);
    }

    private Instant getInstant(String str) throws JwtInvalidException {
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if (!(be0Q instanceof GE0) || !(this.payload.q(str).i().O instanceof Number)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a timestamp"));
        }
        try {
            return Instant.ofEpochMilli((long) (this.payload.q(str).i().f() * 1000.0d));
        } catch (NumberFormatException e) {
            throw new JwtInvalidException("claim " + str + " is not a timestamp: " + e);
        }
    }

    private String getStringClaimInternal(String str) throws JwtInvalidException {
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof String)) {
            return this.payload.q(str).l();
        }
        throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a string"));
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private void validateAudienceClaim() throws JwtInvalidException {
        if (this.payload.O.containsKey("aud")) {
            BE0 be0Q = this.payload.q("aud");
            be0Q.getClass();
            if (!((be0Q instanceof GE0) && (this.payload.q("aud").i().O instanceof String)) && getAudiences().size() < 1) {
                throw new JwtInvalidException("invalid JWT payload: claim aud is present but empty.");
            }
        }
    }

    private void validateStringClaim(String str) throws JwtInvalidException {
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if (!(be0Q instanceof GE0) || !(this.payload.q(str).i().O instanceof String)) {
                throw new JwtInvalidException(AbstractC6079mb1.e("invalid JWT payload: claim ", str, " is not a string."));
            }
        }
    }

    private void validateTimestampClaim(String str) throws JwtInvalidException {
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if (!(be0Q instanceof GE0) || !(this.payload.q(str).i().O instanceof Number)) {
                throw new JwtInvalidException(AbstractC6079mb1.e("invalid JWT payload: claim ", str, " is not a number."));
            }
            double dF = this.payload.q(str).i().f();
            if (dF > 2.53402300799E11d || dF < 0.0d) {
                throw new JwtInvalidException(AbstractC6079mb1.e("invalid JWT payload: claim ", str, " has an invalid timestamp"));
            }
        }
    }

    public Set<String> customClaimNames() {
        HashSet hashSet = new HashSet();
        for (String str : (WN0) this.payload.O.keySet()) {
            if (!JwtNames.isRegisteredName(str)) {
                hashSet.add(str);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public List<String> getAudiences() throws JwtInvalidException {
        if (!hasAudiences()) {
            throw new JwtInvalidException("claim aud does not exist");
        }
        BE0 be0Q = this.payload.q("aud");
        be0Q.getClass();
        if (be0Q instanceof GE0) {
            if (be0Q.i().O instanceof String) {
                return Collections.unmodifiableList(Arrays.asList(be0Q.l()));
            }
            throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", be0Q));
        }
        if (!(be0Q instanceof C8664wE0)) {
            throw new JwtInvalidException("claim aud is not a string or a JSON array");
        }
        C8664wE0 c8664wE0G = be0Q.g();
        ArrayList arrayList = c8664wE0G.O;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            BE0 be0O = c8664wE0G.o(i);
            be0O.getClass();
            if (!(be0O instanceof GE0) || !(c8664wE0G.o(i).i().O instanceof String)) {
                throw new JwtInvalidException(String.format("invalid audience: got %s; want a string", c8664wE0G.o(i)));
            }
            arrayList2.add(c8664wE0G.o(i).l());
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public Boolean getBooleanClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof Boolean)) {
            return Boolean.valueOf(this.payload.q(str).e());
        }
        throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a boolean"));
    }

    public Instant getExpiration() {
        return getInstant("exp");
    }

    public Instant getIssuedAt() {
        return getInstant("iat");
    }

    public String getIssuer() {
        return getStringClaimInternal("iss");
    }

    public String getJsonArrayClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if (be0Q instanceof C8664wE0) {
            return this.payload.q(str).g().toString();
        }
        throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a JSON array"));
    }

    public String getJsonObjectClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if (be0Q instanceof EE0) {
            return this.payload.q(str).h().toString();
        }
        throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a JSON object"));
    }

    public String getJsonPayload() {
        return this.payload.toString();
    }

    public String getJwtId() {
        return getStringClaimInternal("jti");
    }

    public Instant getNotBefore() {
        return getInstant("nbf");
    }

    public Double getNumberClaim(String str) throws JwtInvalidException {
        JwtNames.validate(str);
        if (!this.payload.O.containsKey(str)) {
            throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " does not exist"));
        }
        BE0 be0Q = this.payload.q(str);
        be0Q.getClass();
        if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof Number)) {
            return Double.valueOf(this.payload.q(str).f());
        }
        throw new JwtInvalidException(AbstractC6079mb1.e("claim ", str, " is not a number"));
    }

    public String getStringClaim(String str) {
        JwtNames.validate(str);
        return getStringClaimInternal(str);
    }

    public String getSubject() {
        return getStringClaimInternal("sub");
    }

    public String getTypeHeader() throws JwtInvalidException {
        if (this.typeHeader.isPresent()) {
            return this.typeHeader.get();
        }
        throw new JwtInvalidException("type header is not set");
    }

    public boolean hasAudiences() {
        return this.payload.O.containsKey("aud");
    }

    public boolean hasBooleanClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof Boolean)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasExpiration() {
        return this.payload.O.containsKey("exp");
    }

    public boolean hasIssuedAt() {
        return this.payload.O.containsKey("iat");
    }

    public boolean hasIssuer() {
        return this.payload.O.containsKey("iss");
    }

    public boolean hasJsonArrayClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if (be0Q instanceof C8664wE0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasJsonObjectClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if (be0Q instanceof EE0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasJwtId() {
        return this.payload.O.containsKey("jti");
    }

    public boolean hasNotBefore() {
        return this.payload.O.containsKey("nbf");
    }

    public boolean hasNumberClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof Number)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasStringClaim(String str) {
        JwtNames.validate(str);
        if (this.payload.O.containsKey(str)) {
            BE0 be0Q = this.payload.q(str);
            be0Q.getClass();
            if ((be0Q instanceof GE0) && (this.payload.q(str).i().O instanceof String)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasSubject() {
        return this.payload.O.containsKey("sub");
    }

    public boolean hasTypeHeader() {
        return this.typeHeader.isPresent();
    }

    public boolean isNullClaim(String str) {
        JwtNames.validate(str);
        try {
            return DE0.O.equals(this.payload.q(str));
        } catch (FE0 unused) {
            return false;
        }
    }

    public String toString() {
        EE0 ee0 = new EE0();
        if (this.typeHeader.isPresent()) {
            ee0.m("typ", new GE0(this.typeHeader.get()));
        }
        return ee0 + "." + this.payload;
    }

    private RawJwt(Builder builder) {
        if (!builder.payload.O.containsKey("exp") && !builder.withoutExpiration) {
            throw new IllegalArgumentException("neither setExpiration() nor withoutExpiration() was called");
        }
        if (builder.payload.O.containsKey("exp") && builder.withoutExpiration) {
            throw new IllegalArgumentException("setExpiration() and withoutExpiration() must not be called together");
        }
        this.typeHeader = builder.typeHeader;
        this.payload = builder.payload.d();
    }

    private RawJwt(Optional<String> optional, String str) throws JwtInvalidException {
        this.typeHeader = optional;
        this.payload = JsonUtil.parseJson(str);
        validateStringClaim("iss");
        validateStringClaim("sub");
        validateStringClaim("jti");
        validateTimestampClaim("exp");
        validateTimestampClaim("nbf");
        validateTimestampClaim("iat");
        validateAudienceClaim();
    }
}
