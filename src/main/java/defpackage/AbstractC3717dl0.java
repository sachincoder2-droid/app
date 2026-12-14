package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: dl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3717dl0 {
    public static final Set a = B52.i(EnumC7134qX1.O, EnumC7134qX1.P, EnumC7134qX1.R, EnumC7134qX1.S);
    public static final C2538Yk0 b = new C2538Yk0();

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:211:0x033f  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:271:0x0431  */
    /* JADX WARN: Code duplicated, block: B:273:0x0436  */
    /* JADX WARN: Code duplicated, block: B:276:0x043d  */
    /* JADX WARN: Code duplicated, block: B:278:0x0440 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:280:0x0445 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:281:0x0447  */
    /* JADX WARN: Code duplicated, block: B:282:0x044a  */
    /* JADX WARN: Code duplicated, block: B:284:0x044f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x0454  */
    /* JADX WARN: Code duplicated, block: B:289:0x045a  */
    /* JADX WARN: Code duplicated, block: B:290:0x045d  */
    /* JADX WARN: Code duplicated, block: B:292:0x0461  */
    /* JADX WARN: Code duplicated, block: B:293:0x0464  */
    /* JADX WARN: Code duplicated, block: B:296:0x046e  */
    /* JADX WARN: Code duplicated, block: B:297:0x0471  */
    /* JADX WARN: Code duplicated, block: B:299:0x0480  */
    /* JADX WARN: Code duplicated, block: B:301:0x0485  */
    /* JADX WARN: Code duplicated, block: B:303:0x0489  */
    /* JADX WARN: Code duplicated, block: B:305:0x049c  */
    /* JADX WARN: Code duplicated, block: B:306:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:308:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:311:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0154  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    public static C2642Zk0 a(C3182bl0 c3182bl0, C2914al0 c2914al0) {
        C2642Zk0 c2642Zk0;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String strConcat;
        String str;
        C2642Zk0 c2642Zk1;
        boolean z6;
        boolean z7;
        int i2;
        boolean z8;
        EnumC2434Xk0 enumC2434Xk0;
        int i3;
        String str2;
        boolean z9;
        int i4;
        int i5;
        int i6 = 1;
        c3182bl0.g++;
        int i7 = c2914al0.e;
        if (i7 == 0 || !c2914al0.d) {
            c3182bl0.b();
            i = 1;
            c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, i7 == 0 ? "off" : "not_allowed", false, 0, 48);
        } else {
            int i8 = 0;
            C3212bs2 c3212bs2 = c2914al0.f;
            if (c3212bs2 != null) {
                long j = c3212bs2.a;
                if (j <= 0 || j == c3182bl0.i || c3212bs2.c > 90000) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (c3212bs2 != null) {
                long j2 = c3212bs2.a;
                if (j2 > 0 && j2 != c3182bl0.i) {
                    c3182bl0.i = j2;
                    c3182bl0.b();
                }
            }
            List list = AbstractC0219Cc0.a;
            List list2 = AbstractC7669sX1.a;
            String str3 = c2914al0.a;
            ArrayList arrayListE = AbstractC7669sX1.e(str3);
            EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC0011Ac0.class);
            List list3 = AbstractC0219Cc0.b;
            boolean z10 = list3 instanceof Collection;
            EnumC0011Ac0 enumC0011Ac0 = EnumC0011Ac0.W;
            if (!z10 || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(str3, (String) it.next(), false)) {
                        enumSetNoneOf.add(enumC0011Ac0);
                        break;
                    }
                }
            }
            if (!arrayListE.isEmpty()) {
                for (C0115Bc0 c0115Bc0 : AbstractC0219Cc0.a) {
                    if (!enumSetNoneOf.contains(c0115Bc0.a)) {
                        int i9 = i8;
                        while (true) {
                            List list4 = c0115Bc0.b;
                            if (list4.size() + i9 > arrayListE.size()) {
                                break;
                            }
                            Iterable iterableE = AbstractC6820pM.e(list4);
                            if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                                YB0 it2 = iterableE.iterator();
                                while (true) {
                                    if (it2.Q) {
                                        int iA = it2.a();
                                        if (((Set) list4.get(iA)).contains(arrayListE.get(iA + i9))) {
                                            i6 = 1;
                                        } else {
                                            i6 = 1;
                                            i9++;
                                        }
                                    }
                                }
                            }
                            enumSetNoneOf.add(c0115Bc0.a);
                            break;
                        }
                        i8 = 0;
                    }
                }
                if (!enumSetNoneOf.contains(enumC0011Ac0)) {
                    int i10 = 0;
                    ArrayList<List> arrayListU0 = AbstractC6552oM.u0(arrayListE, 2, i6, false);
                    if (!arrayListU0.isEmpty()) {
                        for (List list5 : arrayListU0) {
                            String str4 = (String) list5.get(i10);
                            String str5 = (String) list5.get(1);
                            if (AbstractC2894ag3.b(str4, "ha") && AbstractC2894ag3.b(str5, "ha")) {
                                enumSetNoneOf.add(enumC0011Ac0);
                                break;
                            }
                            i10 = 0;
                        }
                    }
                }
            }
            EnumC7134qX1 enumC7134qX1A = AbstractC7669sX1.a(str3);
            String str6 = c2914al0.b;
            if (str6 != null) {
                InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC7753sq0.a;
                z2 = false;
                if (AbstractC5868ln2.x(str6, "[user hansa", false)) {
                    z3 = true;
                }
                if (str6 != null) {
                    InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                    if (AbstractC5868ln2.x(str6, "[user ro raha", z2)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                z5 = c3182bl0.a;
                if (enumSetNoneOf.contains(EnumC0011Ac0.V)) {
                    c3182bl0.b();
                    c2642Zk0 = new C2642Zk0(9, EnumC2434Xk0.c0, 1, "crisis", false, 0, 48);
                } else if (!z4 || (enumC7134qX1A != null && a.contains(enumC7134qX1A))) {
                    c3182bl0.b();
                    if (z4) {
                        strConcat = "cry";
                    } else {
                        strConcat = "sad:".concat(enumC7134qX1A.name().toLowerCase(Locale.ROOT));
                    }
                    str = strConcat;
                    if (z5) {
                        c2642Zk0 = new C2642Zk0(8, EnumC2434Xk0.c0, 1, str, false, 0, 48);
                    } else if (enumC7134qX1A == EnumC7134qX1.O || !c3182bl0.a(true)) {
                        c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, str, false, 0, 48);
                    } else {
                        c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.V, 5, str, false, 0, 48);
                    }
                } else {
                    boolean zContains = enumSetNoneOf.contains(EnumC0011Ac0.O);
                    boolean zContains2 = enumSetNoneOf.contains(EnumC0011Ac0.P);
                    boolean zContains3 = enumSetNoneOf.contains(EnumC0011Ac0.Q);
                    boolean z11 = z3 || enumSetNoneOf.contains(enumC0011Ac0);
                    boolean z12 = c3182bl0.a;
                    EnumC0011Ac0 enumC0011Ac1 = EnumC0011Ac0.U;
                    EnumC7134qX1 enumC7134qX1 = EnumC7134qX1.Q;
                    if (z12 && !zContains && !zContains2 && !zContains3) {
                        if (enumC7134qX1A == enumC7134qX1) {
                            c3182bl0.b();
                            c2642Zk0 = new C2642Zk0(5, EnumC2434Xk0.U, 1, "his_hurt", false, 0, 48);
                        } else {
                            EnumC0011Ac0 enumC0011Ac2 = EnumC0011Ac0.R;
                            boolean zContains4 = enumSetNoneOf.contains(enumC0011Ac2);
                            boolean z13 = enumSetNoneOf.contains(EnumC0011Ac0.S) || enumSetNoneOf.contains(enumC0011Ac1);
                            if (zContains4 || z13) {
                                List list6 = AbstractC0219Cc0.a;
                                ArrayList arrayListE2 = AbstractC7669sX1.e(str3);
                                List<C0115Bc0> list7 = AbstractC0219Cc0.a;
                                if ((list7 instanceof Collection) && list7.isEmpty()) {
                                    i5 = 2;
                                    i4 = 0;
                                } else {
                                    i4 = 0;
                                    for (C0115Bc0 c0115Bc1 : list7) {
                                        if (c0115Bc1.a == enumC0011Ac2 && !arrayListE2.isEmpty()) {
                                            Iterator it3 = arrayListE2.iterator();
                                            while (it3.hasNext()) {
                                                if (((Set) c0115Bc1.b.get(0)).contains((String) it3.next())) {
                                                    i4++;
                                                    if (i4 >= 0) {
                                                        break;
                                                    }
                                                    AbstractC6820pM.p();
                                                    throw null;
                                                }
                                            }
                                        }
                                    }
                                    i5 = 2;
                                }
                                boolean z14 = i4 >= i5 || (zContains4 && z13) || c3182bl0.f;
                                if (i7 == 2 || z14) {
                                    int i11 = ((c3182bl0.d >= 3 || c3182bl0.e >= 2) && c3182bl0.a(true)) ? 3 : 1;
                                    c3182bl0.b();
                                    c2642Zk1 = new C2642Zk0(5, i11 == 3 ? EnumC2434Xk0.W : EnumC2434Xk0.U, i11, zContains4 ? "sorry" : "sweet", false, 0, 48);
                                    c2642Zk0 = c2642Zk1;
                                } else {
                                    c3182bl0.f = true;
                                    c3182bl0.d++;
                                    c2642Zk0 = new C2642Zk0(4, EnumC2434Xk0.X, 1, zContains4 ? "bare_sorry" : "sweet_word", false, 0, 48);
                                }
                            } else if (enumSetNoneOf.contains(EnumC0011Ac0.T)) {
                                if (i7 == 2) {
                                    c3182bl0.b();
                                    c2642Zk0 = new C2642Zk0(7, EnumC2434Xk0.S, 1, "stop", false, 0, 48);
                                } else {
                                    c3182bl0.b = false;
                                    c3182bl0.d++;
                                    c2642Zk0 = new C2642Zk0(7, EnumC2434Xk0.X, 1, "stop", false, 0, 48);
                                }
                            }
                        }
                    }
                    long j3 = c2914al0.c;
                    if (zContains || zContains2 || zContains3) {
                        boolean z15 = c3182bl0.a;
                        String str7 = "tease";
                        if (z15 || (!z11 && (!zContains3 || zContains || zContains2))) {
                            boolean z16 = !z15;
                            if (z16) {
                                c3182bl0.a = true;
                                c3182bl0.c = j3;
                                z6 = false;
                                c3182bl0.d = 0;
                                c3182bl0.e = 0;
                            } else {
                                z6 = false;
                            }
                            c3182bl0.b = true;
                            c3182bl0.f = z6;
                            c3182bl0.d++;
                            if (zContains) {
                                c3182bl0.e++;
                            }
                            if (zContains) {
                                i2 = 2;
                                if (c3182bl0.e >= 2) {
                                    z7 = false;
                                    if (c3182bl0.a(false)) {
                                        z8 = true;
                                    }
                                    if (z8) {
                                        enumC2434Xk0 = EnumC2434Xk0.V;
                                    } else if (zContains && zContains2) {
                                        enumC2434Xk0 = EnumC2434Xk0.X;
                                    } else if (i7 != 1 && z16) {
                                        enumC2434Xk0 = EnumC2434Xk0.a0;
                                    } else if (i7 == 1) {
                                        enumC2434Xk0 = EnumC2434Xk0.Z;
                                    } else {
                                        enumC2434Xk0 = EnumC2434Xk0.Y;
                                    }
                                    EnumC2434Xk0 enumC2434Xk1 = enumC2434Xk0;
                                    if (zContains) {
                                        str7 = "scold";
                                    } else if (zContains2) {
                                        str7 = "dismiss";
                                    }
                                    if (z8) {
                                        i3 = i2;
                                    } else {
                                        i3 = 1;
                                    }
                                    if (z16) {
                                        str2 = "start:";
                                    } else {
                                        str2 = "again:";
                                    }
                                    String strConcat2 = str2.concat(str7);
                                    if (enumC7134qX1A == enumC7134qX1) {
                                        z9 = true;
                                    } else {
                                        z9 = z7;
                                    }
                                    c2642Zk1 = new C2642Zk0(2, enumC2434Xk1, i3, strConcat2, z9, 0, 32);
                                    c2642Zk0 = c2642Zk1;
                                } else {
                                    z7 = false;
                                }
                            } else {
                                z7 = false;
                                i2 = 2;
                            }
                            z8 = z7;
                            if (z8) {
                                enumC2434Xk0 = EnumC2434Xk0.V;
                            } else if (zContains) {
                                if (i7 != 1) {
                                    if (i7 == 1) {
                                        enumC2434Xk0 = EnumC2434Xk0.Z;
                                    } else {
                                        enumC2434Xk0 = EnumC2434Xk0.Y;
                                    }
                                } else if (i7 == 1) {
                                    enumC2434Xk0 = EnumC2434Xk0.Z;
                                } else {
                                    enumC2434Xk0 = EnumC2434Xk0.Y;
                                }
                            } else if (i7 != 1) {
                                if (i7 == 1) {
                                    enumC2434Xk0 = EnumC2434Xk0.Z;
                                } else {
                                    enumC2434Xk0 = EnumC2434Xk0.Y;
                                }
                            } else if (i7 == 1) {
                                enumC2434Xk0 = EnumC2434Xk0.Z;
                            } else {
                                enumC2434Xk0 = EnumC2434Xk0.Y;
                            }
                            EnumC2434Xk0 enumC2434Xk2 = enumC2434Xk0;
                            if (zContains) {
                                str7 = "scold";
                            } else if (zContains2) {
                                str7 = "dismiss";
                            }
                            if (z8) {
                                i3 = i2;
                            } else {
                                i3 = 1;
                            }
                            if (z16) {
                                str2 = "start:";
                            } else {
                                str2 = "again:";
                            }
                            String strConcat3 = str2.concat(str7);
                            if (enumC7134qX1A == enumC7134qX1) {
                                z9 = true;
                            } else {
                                z9 = z7;
                            }
                            c2642Zk1 = new C2642Zk0(2, enumC2434Xk2, i3, strConcat3, z9, 0, 32);
                            c2642Zk0 = c2642Zk1;
                        } else {
                            c2642Zk0 = new C2642Zk0(10, z11 ? EnumC2434Xk0.b0 : EnumC2434Xk0.T, 1, z11 ? "playful" : "tease", false, 0, 48);
                        }
                    } else if (c3182bl0.a) {
                        int i12 = c3182bl0.d + 1;
                        c3182bl0.d = i12;
                        if (i12 > (i7 == 1 ? 10 : 4)) {
                            c3182bl0.b();
                            c2642Zk0 = new C2642Zk0(6, EnumC2434Xk0.U, 1, "fade", false, 0, 48);
                        } else if (j3 - c3182bl0.c > (i7 == 1 ? 1200000L : 480000L)) {
                            c3182bl0.b();
                            c2642Zk0 = new C2642Zk0(6, EnumC2434Xk0.U, 1, "fade", false, 0, 48);
                        } else {
                            c2642Zk0 = new C2642Zk0(3, EnumC2434Xk0.X, 1, "hold", false, 0, 48);
                        }
                    } else if (enumSetNoneOf.contains(enumC0011Ac1) && c3182bl0.a(true)) {
                        c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.W, 4, "love", false, 0, 48);
                    } else if (z) {
                        long j4 = i7 == 1 ? 172800000L : 259200000L;
                        long j5 = c3212bs2.b;
                        if (j5 >= j4) {
                            int i13 = (j5 < 345600000 || !c3182bl0.a(false)) ? 1 : 6;
                            c2642Zk0 = new C2642Zk0(11, i13 == 6 ? EnumC2434Xk0.V : EnumC2434Xk0.X, i13, "gap", false, (int) (j5 / 86400000), 16);
                        } else {
                            c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, "-", false, 0, 48);
                        }
                    } else {
                        c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, "-", false, 0, 48);
                    }
                }
                i = 1;
            } else {
                z2 = false;
            }
            z3 = z2;
            if (str6 != null) {
                InterfaceC0139Bi0 interfaceC0139Bi2 = AbstractC7753sq0.a;
                if (AbstractC5868ln2.x(str6, "[user ro raha", z2)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            z5 = c3182bl0.a;
            if (enumSetNoneOf.contains(EnumC0011Ac0.V)) {
                c3182bl0.b();
                c2642Zk0 = new C2642Zk0(9, EnumC2434Xk0.c0, 1, "crisis", false, 0, 48);
            } else if (z4) {
                c3182bl0.b();
                if (z4) {
                    strConcat = "cry";
                } else {
                    strConcat = "sad:".concat(enumC7134qX1A.name().toLowerCase(Locale.ROOT));
                }
                str = strConcat;
                if (z5) {
                    c2642Zk0 = new C2642Zk0(8, EnumC2434Xk0.c0, 1, str, false, 0, 48);
                } else if (enumC7134qX1A == EnumC7134qX1.O) {
                    c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, str, false, 0, 48);
                } else {
                    c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, str, false, 0, 48);
                }
            } else {
                c3182bl0.b();
                if (z4) {
                    strConcat = "cry";
                } else {
                    strConcat = "sad:".concat(enumC7134qX1A.name().toLowerCase(Locale.ROOT));
                }
                str = strConcat;
                if (z5) {
                    c2642Zk0 = new C2642Zk0(8, EnumC2434Xk0.c0, 1, str, false, 0, 48);
                } else if (enumC7134qX1A == EnumC7134qX1.O) {
                    c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, str, false, 0, 48);
                } else {
                    c2642Zk0 = new C2642Zk0(1, EnumC2434Xk0.S, 1, str, false, 0, 48);
                }
            }
            i = 1;
        }
        if (c2642Zk0.b != i) {
            c3182bl0.h = c3182bl0.g;
        }
        return c2642Zk0;
    }
}
