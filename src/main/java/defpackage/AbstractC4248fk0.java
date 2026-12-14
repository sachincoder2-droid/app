package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: fk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4248fk0 {
    public static final List b = AbstractC6820pM.i("api_key_invalid", "api key not valid", "api key expired", "api_key_expired", "api key is invalid");
    public static final List c = AbstractC6820pM.i("not found", "is not supported for generatecontent", "call listmodels", "unknown model", "does not exist", "no longer available", "has been deprecated", "was deprecated", "has been shut down", "is not available");
    public static final Set d = B52.i("SAFETY", "PROHIBITED_CONTENT", "BLOCKLIST", "SPII", "IMAGE_SAFETY");
    public static final LQ1 e = new LQ1("\"promptTokenCount\"\\s*:\\s*(\\d+)");
    public final EnumC4642hD a;

    public AbstractC4248fk0(EnumC4642hD enumC4642hD) {
        this.a = enumC4642hD;
    }

    public final String a() {
        if (this instanceof C2326Wj0) {
            C2326Wj0 c2326Wj0 = (C2326Wj0) this;
            Object obj = c2326Wj0.f;
            if (obj == null) {
                obj = "-";
            }
            Long l = c2326Wj0.g;
            return "kind=MINUTE_QUOTA retryMs=" + obj + " limit=" + (l != null ? l : "-");
        }
        if (this instanceof C2118Uj0) {
            Long l2 = ((C2118Uj0) this).f;
            return "kind=DAY_QUOTA limit=" + (l2 != null ? l2 : "-");
        }
        if (this instanceof C3713dk0) {
            C3713dk0 c3713dk0 = (C3713dk0) this;
            Object obj2 = c3713dk0.f;
            if (obj2 == null) {
                obj2 = "-";
            }
            Long l3 = c3713dk0.g;
            return "kind=TOKEN_QUOTA retryMs=" + obj2 + " limit=" + (l3 != null ? l3 : "-");
        }
        if (this instanceof C3980ek0) {
            Long l4 = ((C3980ek0) this).f;
            return "kind=UNKNOWN_QUOTA retryMs=" + (l4 != null ? l4 : "-");
        }
        if (this instanceof C2910ak0) {
            return "kind=OVERLOAD http=" + ((C2910ak0) this).f;
        }
        if (this instanceof C3445ck0) {
            C3445ck0 c3445ck0 = (C3445ck0) this;
            return "kind=SLOW firstByte=" + c3445ck0.f + " afterMs=" + c3445ck0.g;
        }
        if (this instanceof C2222Vj0) {
            return "kind=KEY_REFUSED http=" + ((C2222Vj0) this).f;
        }
        if (this instanceof C2430Xj0) {
            C2430Xj0 c2430Xj0 = (C2430Xj0) this;
            return "kind=MODEL_GONE http=" + c2430Xj0.f + " notOnTier=" + c2430Xj0.g;
        }
        if (this instanceof C3178bk0) {
            return "kind=SAFETY reason=" + ((C3178bk0) this).f;
        }
        if (this instanceof C2534Yj0) {
            return "kind=NETWORK cause=".concat(AbstractC5868ln2.p0(60, ((C2534Yj0) this).f));
        }
        if (!(this instanceof C2638Zj0)) {
            throw new C6288nN();
        }
        return "kind=OTHER http=" + ((C2638Zj0) this).f;
    }
}
