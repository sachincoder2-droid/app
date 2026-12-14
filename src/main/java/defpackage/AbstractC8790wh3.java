package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: wh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8790wh3 {
    public static final C4683hN0 a(InterfaceC6289nN0 interfaceC6289nN0) {
        C4683hN0 c4683hN0;
        C6825pN0 c6825pN0F = interfaceC6289nN0.f();
        loop0: while (true) {
            AtomicReference atomicReference = c6825pN0F.a;
            c4683hN0 = (C4683hN0) atomicReference.get();
            if (c4683hN0 != null) {
                break;
            }
            C7747so2 c7747so2B = F63.b();
            AX ax = AbstractC5651l00.a;
            c4683hN0 = new C4683hN0(c6825pN0F, AbstractC1743Qt1.b(c7747so2B, AbstractC8996xU0.a.S));
            do {
                if (atomicReference.compareAndSet(null, c4683hN0)) {
                    AX ax2 = AbstractC5651l00.a;
                    AbstractC5030if3.f(c4683hN0, AbstractC8996xU0.a.S, 0, new C4415gN0(c4683hN0, null), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        return c4683hN0;
    }

    public static final Object b(InterfaceC4458gY interfaceC4458gY, C6298nP1 c6298nP1, InterfaceC4174fU interfaceC4174fU) {
        InterfaceC0178Bs interfaceC0178Bs;
        Object objT;
        boolean z = ((AbstractC2902ai1) interfaceC4458gY).O.a0;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        AbstractC0472En1 abstractC0472En1G = S03.g(interfaceC4458gY);
        if (((AbstractC2902ai1) interfaceC4458gY).O.a0) {
            InterfaceC0178Bs c1114Ks = (InterfaceC0178Bs) Wb3.a(interfaceC4458gY, C1010Js.d0);
            if (c1114Ks == null) {
                c1114Ks = new C1114Ks(interfaceC4458gY);
            }
            interfaceC0178Bs = c1114Ks;
        } else {
            interfaceC0178Bs = null;
        }
        return (interfaceC0178Bs != null && (objT = interfaceC0178Bs.T(abstractC0472En1G, new C5806la1(26, c6298nP1, abstractC0472En1G), interfaceC4174fU)) == XU.O) ? objT : ug2;
    }

    public static byte[] c(byte[] bArr) {
        int i = 12;
        if (bArr.length < 12) {
            return bArr;
        }
        Charset charset = SD.b;
        String str = new String(bArr, 0, 4, charset);
        String str2 = new String(bArr, 8, 4, charset);
        if (str.equals("RIFF") && str2.equals("WAVE")) {
            while (true) {
                int i2 = i + 8;
                if (i2 <= bArr.length) {
                    String str3 = new String(bArr, i, 4, SD.b);
                    int i3 = ((bArr[i + 7] & 255) << 24) | (bArr[i + 4] & 255) | ((bArr[i + 5] & 255) << 8) | ((bArr[i + 6] & 255) << 16);
                    if (i3 >= 0 && i2 <= bArr.length) {
                        if (str3.equals("data")) {
                            return AbstractC0450Ei.r(bArr, i2, Math.min(i3 + i2, bArr.length));
                        }
                        i = (i3 & 1) + i2 + i3;
                    }
                }
            }
        }
        return bArr;
    }
}
