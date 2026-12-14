package defpackage;

import java.io.Closeable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: uh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8254uh3 {
    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC4887i73.a(th, th2);
            }
        }
    }

    public static final long b(InterfaceC1300Mm2 interfaceC1300Mm2) {
        if (interfaceC1300Mm2 instanceof C0989Jm2) {
            return Long.MIN_VALUE;
        }
        if (interfaceC1300Mm2 instanceof C1197Lm2) {
            return ((C1197Lm2) interfaceC1300Mm2).a;
        }
        if (interfaceC1300Mm2 instanceof C1093Km2) {
            return ((C1093Km2) interfaceC1300Mm2).d;
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002d  */
    public static final String c(XM0 xm0, boolean z, String str, int i, EnumC0871Ij0 enumC0871Ij0) {
        String str2;
        if (z || xm0 == XM0.T) {
            return "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
        }
        if (xm0 == XM0.U) {
            return "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
        }
        if (xm0 != XM0.Q) {
            if (xm0 == XM0.O) {
                return "Ek second ruko, tumhara license check ho raha hai... phir se bolo na, main kar dungi.";
            }
            if (xm0 == XM0.S) {
                return "Net nahi mil raha isliye license verify nahi ho paa raha 🥺 ek baar internet on karke dobara bolo, main turant kar dungi.";
            }
            XM0 xm1 = XM0.R;
            if (xm0 == xm1 && str.equals("clock_skew")) {
                return "Tumhare phone ki date/time galat hai isliye license verify nahi ho paa raha 🥺 Settings > Date & time me 'automatic' on kar do, phir dobara bolo.";
            }
            if (xm0 == xm1 && str.equals("bad_response")) {
                return "Server ka jawaab verify nahi ho paa raha — lagta hai net beech me kuch badal raha hai 🥺 Wifi ya mobile data switch karke dobara bolo na.";
            }
            if (xm0 == xm1 && str.equals("unbound")) {
                return "Tumhari key abhi kisi phone se linked nahi hai. App ki Upgrade screen pe key dobara daal do na, phir main sab kar dungi 🥺";
            }
            if (xm0 == xm1 && str.equals("other_device")) {
                return "Ye key abhi dusre phone pe active hai. getmaya.online dashboard se us phone ko unlink karke yahan key daalo, phir main sab kar dungi 🥺";
            }
            return xm0 == xm1 ? "Tumhara license ab valid nahi hai — getmaya.online pe check kar lo na, phir main sab kar dungi 🥺" : "License activate nahi hai isliye main abhi ye kaam nahi kar sakti. Sir, licence activate karo na — phir main sab kar dungi 🥺";
        }
        int iC = AbstractC0094Ax.C(i);
        char c = 2;
        if (iC != 6) {
            if (iC == 7) {
                c = 6;
            } else if (iC != 8) {
                c = 0;
            }
        } else if (!"".equals("upstream") && !"".equals("internal")) {
            if ("".equals("busy")) {
                c = 6;
            } else if (enumC0871Ij0 == EnumC0871Ij0.S) {
                c = 5;
            } else if (enumC0871Ij0 == EnumC0871Ij0.Q) {
                c = 3;
            } else {
                c = enumC0871Ij0 == EnumC0871Ij0.R ? (char) 4 : (char) 1;
            }
        }
        if (c == 1) {
            str2 = "Tumhara license to active hai, par phone pe abhi internet nahi chal raha, isliye server se live confirmation nahi mil paa raha 🥺 internet aate hi main khud dobara check kar lungi, phir bolo, main turant kar dungi.";
        } else if (c == 5) {
            str2 = "Tumhara license to active hai, par phone ne is app ka internet rok rakha hai, isliye license ki live confirmation nahi aa rahi 🥺 Phone ki Settings me is app ka Data usage kholo aur background data on karo, Data Saver ya Battery Saver on ho to band karo, phir dobara bolo.";
        } else if (c == 4) {
            str2 = "Tumhara license to active hai aur internet bhi chal raha hai, par hamara server confirmation nahi de paa raha. Koi VPN ya DNS changer app on ho to use band karke dobara bolo, warna main khud dobara check kar rahi hoon, ek minute me phir bolo.";
        } else if (c == 3) {
            str2 = "Tumhara license to active hai aur tumhara internet bhi chal raha hai, bas is connection se hamare server tak license ki confirmation nahi pahunch rahi. Main khud dobara check kar rahi hoon, ek minute me phir bolo. Baar baar aisa ho to Wi-Fi aur mobile data badal ke dekho.";
        } else if (c == 6) {
            str2 = "Tumhara license to active hai, tumhare internet me bhi koi dikkat nahi. Hamare server pe abhi bahut requests hain, isliye confirmation ruki hui hai. Main khud dobara check kar rahi hoon, thodi der me phir bolo.";
        } else if (c != 0) {
            str2 = "Tumhara license to active hai. Dikkat hamare server ki taraf se hai, tumhare phone ya internet me nahi, isliye abhi live confirmation nahi mil rahi. Main khud dobara check kar rahi hoon, thodi der me phir bolo.";
        } else if (i == 4) {
            str2 = "Tumhara license is phone pe active dikh raha hai, par hamare server ne abhi tak use confirm nahi kiya. Abhi abhi activate kiya ho to ek do minute lag sakte hain, main khud dobara check kar rahi hoon. Thodi der me phir bolo.";
        } else if (i == 6) {
            str2 = "Server ka jawab verify nahi ho paa raha 🥺 Phone ki date/time galat ho to Settings > Date & time me 'automatic' on karo, warna Wi-Fi ya mobile data badal ke dobara bolo.";
        } else {
            str2 = i == 5 ? "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo." : "Tumhara license to active hai, bas server se is baat-cheet ki confirmation aa rahi hai. Ek minute me phir se bolo, main turant kar dungi.";
        }
        return str2;
    }

    public static final void d(C6477o42 c6477o42, int i, L02 l02) {
        C8266uk1 c8266uk1 = new C8266uk1(new C6477o42[16]);
        List listG = c6477o42.g(false, false, false);
        while (true) {
            c8266uk1.e(c8266uk1.Q, listG);
            while (c8266uk1.m()) {
                C6477o42 c6477o43 = (C6477o42) c8266uk1.o(c8266uk1.Q - 1);
                AbstractC0472En1 abstractC0472En1C = c6477o43.c();
                if (!(abstractC0472En1C != null ? abstractC0472En1C.g1() : false)) {
                    C8352v42 c8352v42 = C7548s42.m;
                    C5137j42 c5137j42 = c6477o43.d;
                    if (c5137j42.O.containsKey(c8352v42)) {
                        continue;
                    } else {
                        C8352v42 c8352v43 = C7548s42.i;
                        LinkedHashMap linkedHashMap = c5137j42.O;
                        if (linkedHashMap.containsKey(c8352v43)) {
                            continue;
                        } else {
                            AbstractC0472En1 abstractC0472En1C2 = c6477o43.c();
                            if (abstractC0472En1C2 == null) {
                                Cf3.e("Expected semantics node to have a coordinator.");
                                throw null;
                            }
                            C2765aC0 c2765aC0E = Lf3.e(Sg3.e(abstractC0472En1C2));
                            if (c2765aC0E.a < c2765aC0E.c && c2765aC0E.b < c2765aC0E.d) {
                                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) Mh3.c(c5137j42, AbstractC4871i42.e);
                                Object obj = linkedHashMap.get(C7548s42.p);
                                K02 k02 = (K02) (obj != null ? obj : null);
                                if (interfaceC0555Fi0 == null || k02 == null || ((Number) k02.b.a()).floatValue() <= 0.0f) {
                                    listG = c6477o43.g(false, false, false);
                                } else {
                                    int i2 = i + 1;
                                    l02.k(new N02(c6477o43, i2, c2765aC0E, abstractC0472En1C2));
                                    d(c6477o43, i2, l02);
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }
}
