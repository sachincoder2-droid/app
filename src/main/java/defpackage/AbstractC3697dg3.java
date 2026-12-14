package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* JADX INFO: renamed from: dg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3697dg3 {
    public static final C6869pY0 a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new C6869pY0(matcher, charSequence);
        }
        return null;
    }

    public static final C2181Uz b(InterfaceC4174fU interfaceC4174fU) {
        C2181Uz c2181Uz;
        C2181Uz c2181Uz2;
        if (!(interfaceC4174fU instanceof C4313g00)) {
            return new C2181Uz(1, interfaceC4174fU);
        }
        C4313g00 c4313g00 = (C4313g00) interfaceC4174fU;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4313g00.V;
            Object obj = atomicReferenceFieldUpdater.get(c4313g00);
            C2659Zo1 c2659Zo1 = AbstractC7797t03.b;
            c2181Uz = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c4313g00, c2659Zo1);
                c2181Uz2 = null;
                break;
            }
            if (obj instanceof C2181Uz) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c4313g00, obj, c2659Zo1)) {
                        c2181Uz2 = (C2181Uz) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c4313g00) == obj);
            } else if (obj != c2659Zo1 && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c2181Uz2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2181Uz.U;
            Object obj2 = atomicReferenceFieldUpdater2.get(c2181Uz2);
            if (!(obj2 instanceof C5216jN) || ((C5216jN) obj2).d == null) {
                C2181Uz.T.set(c2181Uz2, 536870911);
                atomicReferenceFieldUpdater2.set(c2181Uz2, C9411z2.O);
                c2181Uz = c2181Uz2;
            } else {
                c2181Uz2.q();
            }
            if (c2181Uz != null) {
                return c2181Uz;
            }
        }
        return new C2181Uz(2, interfaceC4174fU);
    }

    public static final void c(InterfaceC2077Tz interfaceC2077Tz, InterfaceC1453Nz interfaceC1453Nz) {
        if (!(interfaceC2077Tz instanceof C2181Uz)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C2181Uz) interfaceC2077Tz).z(interfaceC1453Nz);
    }

    public static final String d(String str, JSONObject jSONObject) {
        return (!jSONObject.has(str) || jSONObject.isNull(str)) ? "" : jSONObject.optString(str, "");
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009 A[PHI: r0
  0x0009: PHI (r0v4 float) = (r0v1 float), (r0v2 float) binds: [B:3:0x0007, B:6:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    public static int e(float f, int i) {
        int i2 = i & 16777215;
        float f2 = 0.0f;
        if (f < 0.0f) {
            f = f2;
        } else {
            f2 = 1.0f;
            if (f > 1.0f) {
                f = f2;
            }
        }
        return (((int) (f * 255.0f)) << 24) | i2;
    }
}
