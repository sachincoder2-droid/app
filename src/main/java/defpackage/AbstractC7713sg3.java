package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: sg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7713sg3 {
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, DA da, EA ea, C6685or c6685or, JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1179621553);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(e92) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(da) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.g(ea) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c7639sQ.g(c6685or) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c7639sQ.i(jn) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            long j = da.a;
            ea.getClass();
            c7639sQ.b0(-1763481333);
            c7639sQ.b0(-734838460);
            C6536oI c6536oI = C6300nQ.a;
            Object objQ = c7639sQ.Q();
            if (objQ == c6536oI) {
                objQ = T03.h(new K10(ea.a), H53.Y);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            c7639sQ.r(false);
            AbstractC0169Bp2.a(interfaceC3170bi1, e92, j, da.b, 0.0f, ((K10) ((InterfaceC6123mk1) objQ).getValue()).O, c6685or, ZF2.m(664103990, c7639sQ, new C3955ef(jn, 1)), c7639sQ, (i2 & 14) | 12582912 | (i2 & 112) | ((i2 << 6) & 3670016), 16);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(interfaceC3170bi1, e92, da, ea, c6685or, jn, i, 3);
        }
    }

    public static String c(int i, int i2, String str, String str2) {
        String str3;
        String strConcat = AbstractC8011tn2.o(str2) ? "" : " Jawab: ".concat(AbstractC5868ln2.p0(200, str2));
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            StringBuilder sbL = AbstractC1329Mu.l("Webhook pe bhej diya - ", i2, str, " ne HTTP ", " diya.");
            sbL.append(strConcat);
            return sbL.toString();
        }
        if (iC == 1) {
            return AbstractC0707Gu0.l(i2, str, " ne HTTP ", " (redirect) diya - Google Apps Script me aisa hi hota hai: script chal chuka hota hai aur data aksar save ho jata hai. Main redirect follow nahi karti (payload wahan nahi bhejungi jahan tumne approve nahi kiya). Sheet khol ke dekh lo; dobara bhejne se duplicate row ban sakti hai, to main phir se stage nahi kar rahi.");
        }
        if (iC == 2) {
            str3 = " diya - request mana kar di, data save nahi hua. URL aur access check karo.";
        } else if (iC == 3) {
            str3 = " diya (too many requests) - data save nahi hua. Thodi der baad dobara bolo.";
        } else {
            if (iC != 4) {
                throw new C6288nN();
            }
            str3 = " diya - pata nahi data pahuncha ya nahi. Wahan check kar lo; main khud se dobara nahi bhejungi.";
        }
        return AbstractC1258Mc0.i(str, i2, " ne HTTP ", str3, strConcat);
    }
}
