package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: lI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5732lI {
    public long A;
    public int B;
    public final Set a;
    public final long b;
    public final long c;
    public final long d;
    public final PN1 e;
    public final InterfaceC0139Bi0 f;
    public final String g;
    public EnumC3991en h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public boolean n;
    public boolean o;
    public EnumC6382ni1 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public boolean w;
    public N7 x;
    public final int[] y;
    public long z;

    public C5732lI(Set set, long j, long j2, InterfaceC0139Bi0 interfaceC0139Bi0, String str, int i) {
        j = (i & 4) != 0 ? 15000L : j;
        j2 = (i & 8) != 0 ? 25000L : j2;
        ON1 on1 = PN1.O;
        interfaceC0139Bi0 = (i & 32) != 0 ? null : interfaceC0139Bi0;
        str = (i & 64) != 0 ? "" : str;
        this.a = set;
        this.b = 700L;
        this.c = j;
        this.d = j2;
        this.e = on1;
        this.f = interfaceC0139Bi0;
        this.g = str;
        this.B = 1;
        this.m = j2 > j ? j + on1.i((j2 - j) + 1) : j;
        this.y = new int[EnumC4259fn.p0.d()];
        this.z = -1L;
        this.A = -4611686018427387904L;
    }

    public final void a(EnumC4259fn enumC4259fn, String str, long j) {
        N7 n7 = this.x;
        if (n7 != null) {
            b(n7, "superseded");
        }
        this.x = new N7(enumC4259fn, j, str);
    }

    public final void b(N7 n7, String str) {
        if (this.x == n7) {
            this.x = null;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.f;
        if (interfaceC0139Bi0 != null) {
            String str2 = ((EnumC4259fn) n7.Q).O;
            String str3 = this.g;
            String strConcat = str3.length() == 0 ? "" : " at=".concat(str3);
            StringBuilder sbN = AbstractC0094Ax.n("AVATAR cue dropped cue=", str2, " why=", str, " reason=");
            sbN.append((String) n7.O);
            sbN.append(strConcat);
            interfaceC0139Bi0.k(sbN.toString());
        }
    }

    public final EnumC3991en c(int i, long j) {
        int[] iArr;
        int size;
        EnumC3991en enumC3991enP;
        N7 n7 = this.x;
        if (n7 == null) {
            return null;
        }
        EnumC4259fn enumC4259fn = (EnumC4259fn) n7.Q;
        List list = enumC4259fn.P;
        int i2 = 0;
        boolean z = i == 5;
        int iOrdinal = enumC4259fn.ordinal();
        int size2 = list.size();
        boolean z2 = false;
        while (true) {
            if (i2 >= size2) {
                if (!z2) {
                    b(n7, "no_clip");
                }
                return null;
            }
            iArr = this.y;
            size = (iArr[iOrdinal] + i2) % list.size();
            enumC3991enP = (EnumC3991en) list.get(size);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (true) {
                if (enumC3991enP != null) {
                    Set set = this.a;
                    String str = enumC3991enP.O;
                    if (set.contains(str)) {
                        break;
                    }
                    if (linkedHashSet.add(str)) {
                        String str2 = enumC3991enP.Q;
                        if (str2 != null) {
                            EnumC3991en.S.getClass();
                            enumC3991enP = C7191qj1.p(str2);
                        } else {
                            enumC3991enP = null;
                        }
                    }
                }
                enumC3991enP = null;
                break;
            }
            if (enumC3991enP != null && !enumC3991enP.P) {
                if (!z) {
                    break;
                }
                EnumC3991en.S.getClass();
                if (EnumC3991en.Z.contains(enumC3991enP)) {
                    break;
                }
                z2 = true;
            }
            i2++;
        }
        if (enumC3991enP == this.h && this.j) {
            b(n7, "same_clip");
            return null;
        }
        iArr[iOrdinal] = (size + 1) % list.size();
        this.x = null;
        d(enumC3991enP, j, (String) n7.O, 3);
        EnumC3991en.S.getClass();
        this.k = EnumC3991en.Z.contains(enumC3991enP);
        return enumC3991enP;
    }

    public final void d(EnumC3991en enumC3991en, long j, String str, int i) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        String str2;
        EnumC3991en enumC3991en2 = this.h;
        if (enumC3991en != enumC3991en2 && (interfaceC0139Bi0 = this.f) != null) {
            if (enumC3991en2 == null || (str2 = enumC3991en2.O) == null) {
                str2 = "-";
            }
            String str3 = enumC3991en.O;
            String str4 = this.g;
            String strConcat = str4.length() == 0 ? "" : " at=".concat(str4);
            StringBuilder sbN = AbstractC0094Ax.n("AVATAR clip ", str2, " -> ", str3, " reason=");
            sbN.append(str);
            sbN.append(strConcat);
            interfaceC0139Bi0.k(sbN.toString());
        }
        this.o = false;
        this.h = enumC3991en;
        this.i = j;
        this.B = i;
        this.j = !enumC3991en.P;
        this.k = false;
        if (enumC3991en == EnumC3991en.a0) {
            this.l = j;
        }
    }

    public final EnumC3991en e(int i, EnumC6382ni1 enumC6382ni1, long j) {
        EnumC3991en enumC3991en;
        Set set;
        String str;
        List list;
        EnumC3991en enumC3991enC;
        int i2;
        EnumC3991en enumC3991enC2;
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            enumC3991en = EnumC3991en.b0;
        } else if (iC == 1) {
            enumC3991en = enumC6382ni1 == EnumC6382ni1.R ? EnumC3991en.c0 : EnumC3991en.a0;
        } else if (iC == 2) {
            enumC3991en = EnumC3991en.d0;
        } else if (iC == 3) {
            enumC3991en = EnumC3991en.e0;
        } else if (iC == 4) {
            int iOrdinal = enumC6382ni1.ordinal();
            if (iOrdinal == 0) {
                enumC3991en = EnumC3991en.g0;
            } else if (iOrdinal == 1) {
                enumC3991en = EnumC3991en.f0;
            } else if (iOrdinal == 2) {
                enumC3991en = EnumC3991en.i0;
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                enumC3991en = EnumC3991en.h0;
            }
        } else {
            if (iC != 5) {
                throw new C6288nN();
            }
            enumC3991en = EnumC3991en.a0;
        }
        Set set2 = this.a;
        EnumC3991en enumC3991enC3 = AbstractC7450rh3.c(enumC3991en, set2);
        if (enumC3991enC3 == null) {
            return null;
        }
        if (i != 3) {
            this.z = -1L;
        } else if (this.z < 0) {
            this.z = j;
        }
        boolean z = false;
        boolean z2 = (i == 1 || i == 6) ? false : true;
        N7 n7 = this.x;
        if (n7 == null) {
            set = set2;
        } else if (z2) {
            set = set2;
            if (j - n7.P > 6000) {
                b(n7, "stale");
            }
        } else {
            b(n7, i == 6 ? "fault" : "asleep");
            set = set2;
        }
        if (this.j && this.h != null) {
            if (i != 5 || this.k) {
                return (this.x == null || !((i2 = this.B) == 2 || i2 == 3) || j - this.i < 1500 || (enumC3991enC2 = c(i, j)) == null) ? this.h : enumC3991enC2;
            }
            this.j = false;
            this.k = false;
        }
        if ((i == 3 || i == 5) && !this.n) {
            this.n = true;
            EnumC3991en.S.getClass();
            C5911ly1 c5911ly1B = AbstractC7450rh3.b(this.r, EnumC3991en.U, set);
            if (c5911ly1B != null) {
                EnumC3991en enumC3991en2 = (EnumC3991en) c5911ly1B.O;
                this.r = ((Number) c5911ly1B.P).intValue();
                if (!enumC3991en2.P && enumC3991en2 != this.h) {
                    d(enumC3991en2, j, "greet", 4);
                    return enumC3991en2;
                }
            }
        }
        if (this.v) {
            this.v = false;
            if (i != 5) {
                EnumC3991en.S.getClass();
                C5911ly1 c5911ly1B2 = AbstractC7450rh3.b(this.u, EnumC3991en.X, set);
                if (c5911ly1B2 != null) {
                    EnumC3991en enumC3991en3 = (EnumC3991en) c5911ly1B2.O;
                    this.u = ((Number) c5911ly1B2.P).intValue();
                    if (!enumC3991en3.P) {
                        d(enumC3991en3, j, "tap", 4);
                        return enumC3991en3;
                    }
                }
            }
        }
        if (i == 1 && this.w) {
            this.w = false;
            this.n = false;
            EnumC3991en.S.getClass();
            C5911ly1 c5911ly1B3 = AbstractC7450rh3.b(0, EnumC3991en.Y, set);
            if (c5911ly1B3 != null) {
                EnumC3991en enumC3991en4 = (EnumC3991en) c5911ly1B3.O;
                if (!enumC3991en4.P) {
                    d(enumC3991en4, j, "sleep", 4);
                    return enumC3991en4;
                }
            }
        }
        if (i != 1) {
            this.w = true;
        }
        if (i == 1) {
            this.n = false;
        }
        if (this.x != null && (enumC3991enC = c(i, j)) != null) {
            return enumC3991enC;
        }
        EnumC6382ni1 enumC6382ni2 = this.p;
        if (enumC6382ni2 != null && enumC6382ni2 != enumC6382ni1) {
            z = true;
        }
        this.p = enumC6382ni1;
        if (z && z2 && i != 5) {
            int iOrdinal2 = enumC6382ni1.ordinal();
            if (iOrdinal2 == 0) {
                EnumC3991en.S.getClass();
                list = EnumC3991en.V;
            } else if (iOrdinal2 == 1) {
                EnumC3991en.S.getClass();
                list = EnumC3991en.W;
            } else {
                if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                    throw new C6288nN();
                }
                list = Q50.O;
            }
            EnumC6382ni1 enumC6382ni3 = EnumC6382ni1.O;
            C5911ly1 c5911ly1B4 = AbstractC7450rh3.b(enumC6382ni1 == enumC6382ni3 ? this.s : this.t, list, set);
            if (c5911ly1B4 != null) {
                EnumC3991en enumC3991en5 = (EnumC3991en) c5911ly1B4.O;
                int iIntValue = ((Number) c5911ly1B4.P).intValue();
                if (enumC6382ni1 == enumC6382ni3) {
                    this.s = iIntValue;
                } else {
                    this.t = iIntValue;
                }
                if (!enumC3991en5.P && enumC3991en5 != this.h) {
                    d(enumC3991en5, j, "mood_".concat(enumC6382ni1.name().toLowerCase(Locale.ROOT)), 4);
                    return enumC3991en5;
                }
            }
        }
        EnumC3991en enumC3991en6 = this.h;
        if (enumC3991enC3 != enumC3991en6) {
            if (enumC3991en6 != null && !this.o && j - this.i < this.b) {
                return enumC3991en6;
            }
            switch (i) {
                case 1:
                    str = "DORMANT";
                    break;
                case 2:
                    str = "WAKING";
                    break;
                case 3:
                    str = "HEARING";
                    break;
                case 4:
                    str = "THINKING";
                    break;
                case 5:
                    str = "SPEAKING";
                    break;
                case 6:
                    str = "FAULT";
                    break;
                default:
                    throw null;
            }
            d(enumC3991enC3, j, "phase_".concat(str.toLowerCase(Locale.ROOT)), 1);
            return enumC3991enC3;
        }
        if (enumC3991enC3 == EnumC3991en.d0) {
            long j2 = this.z;
            if (j2 >= 0 && j - j2 >= 5000 && j - this.A >= 8000) {
                this.A = j;
                EnumC3991en enumC3991enC4 = AbstractC7450rh3.c(EnumC3991en.q0, set);
                if (enumC3991enC4 != null && !enumC3991enC4.P) {
                    d(enumC3991enC4, j, "listening_nod", 2);
                    return enumC3991enC4;
                }
            }
        }
        EnumC3991en enumC3991en7 = EnumC3991en.a0;
        if (enumC3991enC3 == enumC3991en7 && j - this.l >= this.m) {
            this.l = j;
            long j3 = this.d;
            long jI = this.c;
            if (j3 > jI) {
                jI += this.e.i((j3 - jI) + 1);
            }
            this.m = jI;
            EnumC3991en.S.getClass();
            C5911ly1 c5911ly1B5 = AbstractC7450rh3.b(this.q, EnumC3991en.T, set);
            if (c5911ly1B5 != null) {
                EnumC3991en enumC3991en8 = (EnumC3991en) c5911ly1B5.O;
                this.q = ((Number) c5911ly1B5.P).intValue();
                if (enumC3991en8 != enumC3991en7) {
                    d(enumC3991en8, j, "idle_break", 2);
                    return enumC3991en8;
                }
            }
        }
        return this.h;
    }
}
