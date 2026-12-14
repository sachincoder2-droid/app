package defpackage;

import java.util.HashSet;
import java.util.Locale;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4815hs {
    public final String a;
    public final String b;
    public final InterfaceC0555Fi0 c;
    public final C2630Zh0 d;
    public final InterfaceC0139Bi0 e;
    public final InterfaceC0139Bi0 f;
    public final C7398rW2 g;
    public final InterfaceC0035Ai0 h;
    public volatile int i;
    public volatile X7 j;
    public volatile Boolean k;
    public volatile EnumC2318Wh0 l;
    public WU m;
    public WX n;
    public final HashSet o;
    public int p;
    public volatile String q;
    public volatile long r;
    public volatile String s;
    public volatile long t;
    public volatile boolean u;
    public volatile boolean v;

    public C4815hs(String str, String str2, InterfaceC0555Fi0 interfaceC0555Fi0, C2630Zh0 c2630Zh0, C2862aa1 c2862aa1, C7398rW2 c7398rW2, int i) {
        Object nu1;
        C6724p01 c6724p01 = C6724p01.p0;
        c7398rW2 = (i & 64) != 0 ? null : c7398rW2;
        C2357Wr c2357Wr = C2357Wr.W;
        this.a = str;
        this.b = str2;
        this.c = interfaceC0555Fi0;
        this.d = c2630Zh0;
        this.e = c2862aa1;
        this.f = c6724p01;
        this.g = c7398rW2;
        this.h = c2357Wr;
        boolean zO = AbstractC8011tn2.o(str2);
        boolean z = true;
        this.i = zO ? 2 : 1;
        this.o = new HashSet();
        this.s = "";
        if (this.i == 1 && c7398rW2 != null) {
            long jLongValue = ((Number) c2357Wr.a()).longValue();
            try {
                nu1 = Long.valueOf(((Number) ((InterfaceC0035Ai0) c7398rW2.Q).a()).longValue());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            long jLongValue2 = ((Number) (nu1 instanceof NU1 ? 0L : nu1)).longValue();
            if (jLongValue2 > 0) {
                long j = jLongValue - jLongValue2;
                if (0 <= j && j < 21600000) {
                    this.i = 3;
                    this.u = true;
                    this.j = (X7) this.c.j((String) c7398rW2.P, Boolean.FALSE);
                    this.f.k(AbstractC6079mb1.f("AGENTIC brain ", this.b, " rested - starting on ", (String) c7398rW2.P, "; the saved model is untouched"));
                    return;
                }
            }
        }
        if (this.i != 1) {
            C2630Zh0 c2630Zh1 = this.d;
            C2221Vj c2221VjH = c2630Zh1 != null ? c2630Zh1.h() : null;
            this.j = c2221VjH != null ? (X7) this.c.j(c2221VjH.a, Boolean.TRUE) : null;
            this.k = c2221VjH != null ? Boolean.valueOf(c2221VjH.c) : Boolean.FALSE;
            return;
        }
        InterfaceC0555Fi0 interfaceC0555Fi1 = this.c;
        String str3 = this.b;
        if (!AbstractC8011tn2.l(str3, ":free", false) && !str3.equals("openrouter/free")) {
            z = false;
        }
        this.j = (X7) interfaceC0555Fi1.j(str3, Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC4174fU interfaceC4174fU) {
        C3476cs c3476cs;
        VX vxI;
        C4815hs c4815hs;
        if (interfaceC4174fU instanceof C3476cs) {
            c3476cs = (C3476cs) interfaceC4174fU;
            int i = c3476cs.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3476cs.U = i - Integer.MIN_VALUE;
            } else {
                c3476cs = new C3476cs(this, interfaceC4174fU);
            }
        } else {
            c3476cs = new C3476cs(this, interfaceC4174fU);
        }
        Object obj = c3476cs.S;
        XU xu = XU.O;
        int i2 = c3476cs.U;
        if (i2 == 0) {
            Gg3.i(obj);
            X7 x7 = this.j;
            if (x7 != null) {
                return x7;
            }
            if (this.i == 1 || (vxI = i()) == null) {
                return null;
            }
            C3743ds c3743ds = new C3743ds(vxI, null);
            c3476cs.R = this;
            c3476cs.U = 1;
            if (AbstractC6885pb3.q(15000L, c3743ds, c3476cs) == xu) {
                return xu;
            }
            c4815hs = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4815hs = c3476cs.R;
            Gg3.i(obj);
        }
        return c4815hs.j;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Q7 q7, InterfaceC4174fU interfaceC4174fU) {
        C4011es c4011es;
        C2221Vj c2221VjH;
        C4815hs c4815hs;
        Object obj;
        String str;
        String str2;
        if (interfaceC4174fU instanceof C4011es) {
            c4011es = (C4011es) interfaceC4174fU;
            int i = c4011es.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4011es.V = i - Integer.MIN_VALUE;
            } else {
                c4011es = new C4011es(this, interfaceC4174fU);
            }
        } else {
            c4011es = new C4011es(this, interfaceC4174fU);
        }
        Object objQ = c4011es.T;
        XU xu = XU.O;
        int i2 = c4011es.V;
        C2221Vj c2221Vj = null;
        if (i2 == 0) {
            Gg3.i(objQ);
            C2630Zh0 c2630Zh0 = this.d;
            if (c2630Zh0 == null) {
                return f(q7);
            }
            c2221VjH = c2630Zh0.h();
            if (c2221VjH == null) {
                this.f.k("AGENTIC brain credit ran out on " + this.b + " - no free pick on record, looking for one");
                VX vxI = i();
                if (vxI != null) {
                    C4279fs c4279fs = new C4279fs(vxI, null);
                    c4011es.R = this;
                    c4011es.S = q7;
                    c4011es.V = 1;
                    objQ = AbstractC6885pb3.q(15000L, c4279fs, c4011es);
                    if (objQ == xu) {
                        return xu;
                    }
                    c4815hs = this;
                } else {
                    c4815hs = this;
                }
                c2221VjH = c2221Vj;
            } else {
                c4815hs = this;
            }
            if (c2221VjH != null || AbstractC8011tn2.o(c2221VjH.a)) {
                InterfaceC0139Bi0 interfaceC0139Bi0 = c4815hs.f;
                String str3 = c4815hs.b;
                obj = c4815hs.l;
                if (obj == null) {
                    obj = "none found";
                }
                interfaceC0139Bi0.k("AGENTIC brain credit ran out on " + str3 + " and no free model works (" + obj + ") - as before");
                return c4815hs.f(q7);
            }
            c4815hs.i = 3;
            c4815hs.j = (X7) c4815hs.c.j(c2221VjH.a, Boolean.TRUE);
            c4815hs.k = Boolean.valueOf(c2221VjH.c);
            String str4 = c4815hs.b;
            String str5 = c2221VjH.a;
            LQ1 lq1 = EnumC6297nP0.O;
            String lowerCase = q7.e.toLowerCase(Locale.ROOT);
            int i3 = (AbstractC5868ln2.x(lowerCase, "openrouter_key_limit", false) || AbstractC5868ln2.x(lowerCase, "key limit", false) || AbstractC5868ln2.x(lowerCase, "limit for this key", false)) ? 2 : 1;
            int iC = AbstractC0094Ax.C(i3);
            if (iC == 0) {
                str = "OpenRouter account me credit khatam ho gaya";
            } else {
                if (iC != 1) {
                    throw new C6288nN();
                }
                str = "Is API key ki kharch limit poori ho gayi";
            }
            int iC2 = AbstractC0094Ax.C(i3);
            if (iC2 == 0) {
                str2 = "credit daalne ke baad";
            } else {
                if (iC2 != 1) {
                    throw new C6288nN();
                }
                str2 = "OpenRouter me key ki limit badhane ke baad";
            }
            c4815hs.q = AbstractC1329Mu.i(" laga diya hai - jawab thode kamzor ya dheeme ho sakte hain, aur free model ki din ki limit hoti hai. Tumhara chuna hua model Settings me waisa hi save hai: ", str2, " agle session se wahi chalega.", AbstractC2868ab2.c(str, ", isliye ", str4, " abhi nahi chal raha. Is session ke liye free model ", str5));
            c4815hs.f.k(AbstractC6079mb1.f("AGENTIC brain credit ran out on ", c4815hs.b, " - free model ", c2221VjH.a, " for this session; the saved model is untouched"));
            return new C2565Yr(false);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        q7 = c4011es.S;
        c4815hs = c4011es.R;
        Gg3.i(objQ);
        C2422Xh0 c2422Xh0 = (C2422Xh0) objQ;
        if (c2422Xh0 != null) {
            c2221Vj = c2422Xh0.a;
        }
        c2221VjH = c2221Vj;
        if (c2221VjH != null) {
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = c4815hs.f;
        String str6 = c4815hs.b;
        obj = c4815hs.l;
        if (obj == null) {
            obj = "none found";
        }
        interfaceC0139Bi1.k("AGENTIC brain credit ran out on " + str6 + " and no free model works (" + obj + ") - as before");
        return c4815hs.f(q7);
    }

    public final String c() {
        String str;
        String strE;
        String str2;
        String str3;
        X7 x7 = this.j;
        if (x7 == null || (str = x7.b) == null) {
            str = "none";
        }
        int iC = AbstractC0094Ax.C(this.i);
        if (iC == 0) {
            strE = "";
        } else if (iC == 1) {
            strE = " (auto free)";
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            if (this.u) {
                str2 = this.b;
                str3 = " (standing in for ";
            } else {
                str2 = this.b;
                str3 = " (free, standing in for ";
            }
            strE = AbstractC6079mb1.e(str3, str2, ")");
        }
        return AbstractC3708dj.j(str, strE);
    }

    public final boolean d() {
        return this.i == 1 && this.g != null;
    }

    public final String e() {
        String str;
        if (this.i != 1 && !this.u) {
            return null;
        }
        EnumC2746a8 enumC2746a8C = AbstractC9450z93.c(this.a);
        return (enumC2746a8C == null || (str = enumC2746a8C.O) == null) ? "LLM" : str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    public final C2461Xr f(Q7 q7) {
        String strA;
        this.q = null;
        boolean z = this.i != 1 && q7.a == EnumC6297nP0.Q;
        String strE = e();
        if (strE != null) {
            EnumC6297nP0 enumC6297nP0 = q7.a;
            enumC6297nP0.getClass();
            String str = "Tumhara " + strE + " ka model";
            int iOrdinal = enumC6297nP0.ordinal();
            if (iOrdinal != 4) {
                switch (iOrdinal) {
                    case 8:
                        strA = AbstractC3708dj.j(str, " abhi jawab nahi de raha. Ek baar phir bolo.");
                        break;
                    case 9:
                        strA = AbstractC3708dj.j(str, " abhi bahut der laga raha hai. Ek baar phir bolo, ya Settings me Voice engine se tez model chuno.");
                        break;
                    case 10:
                        strA = AbstractC3708dj.j(str, " ne khaali jawab diya. Ek baar phir bolo.");
                        break;
                    default:
                        strA = enumC6297nP0.a();
                        break;
                }
            } else {
                strA = AbstractC3708dj.j(str, " ne abhi rate limit laga di hai. Thodi der me phir bolo.");
            }
            if (strA == null) {
                strA = q7.a.a();
            }
        } else {
            strA = q7.a.a();
        }
        if (z) {
            strA = "OpenRouter ne free model ke liye bhi mana kar diya - account ka balance zero se neeche hai, ya is key ki limit poori ho gayi. Thoda credit daalo, ya OpenRouter me key ki limit dekho.";
        }
        return new C2461Xr(q7, strA);
    }

    public final C2461Xr g() {
        EnumC6297nP0 enumC6297nP0;
        EnumC2318Wh0 enumC2318Wh0 = this.l;
        switch (enumC2318Wh0 == null ? -1 : AbstractC3209bs.a[enumC2318Wh0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
            case 7:
            case 8:
                enumC6297nP0 = EnumC6297nP0.X;
                break;
            case 0:
            default:
                throw new C6288nN();
            case 1:
                enumC6297nP0 = EnumC6297nP0.U;
                break;
            case 2:
                enumC6297nP0 = EnumC6297nP0.T;
                break;
            case 3:
                enumC6297nP0 = EnumC6297nP0.Q;
                break;
            case 4:
                enumC6297nP0 = EnumC6297nP0.P;
                break;
            case 5:
            case 6:
                enumC6297nP0 = EnumC6297nP0.W;
                break;
        }
        Object obj = enumC2318Wh0;
        if (enumC2318Wh0 == null) {
            obj = "still looking";
        }
        return new C2461Xr(new Q7(enumC6297nP0, "no free model to ask (" + obj + ")", null, 0, null, null, 60), enumC6297nP0 == EnumC6297nP0.Q ? "OpenRouter ne free model ke liye bhi mana kar diya - account ka balance zero se neeche hai, ya is key ki limit poori ho gayi. Thoda credit daalo, ya OpenRouter me key ki limit dekho." : enumC6297nP0.a());
    }

    /* JADX WARN: Code duplicated, block: B:44:0x005c  */
    public final Object h(Q7 q7, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        boolean z3;
        Object c8832ws;
        int iD = L93.d(q7.d, q7.e);
        synchronized (this) {
            z3 = this.p >= 3;
        }
        int i = this.i;
        EnumC6297nP0 enumC6297nP0 = q7.a;
        int i2 = q7.d;
        boolean z4 = this.d != null;
        boolean z5 = z || z3;
        boolean z6 = this.g != null;
        if (i == 1 && z6 && (enumC6297nP0 == EnumC6297nP0.Y || enumC6297nP0 == EnumC6297nP0.T || enumC6297nP0 == EnumC6297nP0.U || enumC6297nP0 == EnumC6297nP0.V || (enumC6297nP0 == EnumC6297nP0.X && i2 >= 500))) {
            c8832ws = C8564vs.e;
        } else {
            C8564vs c8564vs = C8564vs.b;
            if (i != 1) {
                EnumC6297nP0 enumC6297nP1 = EnumC6297nP0.T;
                if (enumC6297nP0 == enumC6297nP1 && iD == 3) {
                    if (z2) {
                        c8832ws = c8564vs;
                    } else {
                        c8832ws = new C8832ws();
                    }
                } else if ((enumC6297nP0 == enumC6297nP1 || enumC6297nP0 == EnumC6297nP0.R || enumC6297nP0 == EnumC6297nP0.S || enumC6297nP0 == EnumC6297nP0.Y || (enumC6297nP0 == EnumC6297nP0.X && i2 >= 500)) && !z5) {
                    c8832ws = C8564vs.d;
                } else {
                    c8832ws = c8564vs;
                }
            } else if (enumC6297nP0 == EnumC6297nP0.Q && z4) {
                c8832ws = C8564vs.c;
            } else {
                c8832ws = c8564vs;
            }
        }
        if (c8832ws.equals(C8564vs.b)) {
            return f(q7);
        }
        if (c8832ws.equals(C8564vs.e)) {
            C7398rW2 c7398rW2 = this.g;
            if (c7398rW2 == null) {
                return f(q7);
            }
            this.i = 3;
            this.u = true;
            this.j = (X7) this.c.j((String) c7398rW2.P, Boolean.FALSE);
            this.v = true;
            this.q = AbstractC6079mb1.f("Tumhara Gemini ka model (", this.b, ") abhi time pe jawab nahi de raha, ya uski limit khatam ho gayi hai, isliye abhi ", (String) c7398rW2.P, " se baat ho rahi hai. Tumhara chuna hua model Settings me waisa hi save hai, kuch ghante baad app use phir try karega.");
            this.f.k("AGENTIC brain " + this.b + " failed (" + q7.a + " http=" + q7.d + ") - " + ((String) c7398rW2.P) + " takes over; the saved model is untouched");
            return new C2565Yr(false);
        }
        if (c8832ws instanceof C8832ws) {
            this.f.k("AGENTIC brain free requests for this minute are spent - waiting 6000 ms, once");
            return new C2669Zr();
        }
        if (c8832ws.equals(C8564vs.c)) {
            return b(q7, interfaceC4174fU);
        }
        if (!c8832ws.equals(C8564vs.d)) {
            throw new C6288nN();
        }
        C2630Zh0 c2630Zh0 = this.d;
        if (c2630Zh0 == null) {
            return f(q7);
        }
        X7 x7 = this.j;
        C2117Uj c2117Uj = null;
        String str = x7 != null ? x7.b : null;
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            this.o.add(str);
            try {
                c2630Zh0.b(str);
            } catch (Throwable unused) {
            }
            C2117Uj c2117UjE = c2630Zh0.e(str, this.o);
            if (c2117UjE != null) {
                this.p++;
                c2117Uj = c2117UjE;
            }
        }
        if (c2117Uj == null) {
            this.f.k("AGENTIC brain free model " + str + " failed (" + q7.a + ") and the list has no other");
            return f(q7);
        }
        this.j = (X7) this.c.j(c2117Uj.a, Boolean.TRUE);
        this.k = Boolean.valueOf(c2117Uj.b);
        this.f.k("AGENTIC brain free model " + str + " failed (" + q7.a + " http=" + q7.d + ") - trying " + c2117Uj.a + ", once");
        return new C2565Yr(true);
    }

    public final synchronized VX i() {
        C2630Zh0 c2630Zh0 = this.d;
        if (c2630Zh0 == null) {
            return null;
        }
        WU wu = this.m;
        if (wu == null) {
            return null;
        }
        WX wx = this.n;
        if (wx != null) {
            if (!wx.c()) {
                wx = null;
            }
            if (wx != null) {
                return wx;
            }
        }
        WX wxC = AbstractC5030if3.c(wu, AbstractC5651l00.b, new C4547gs(c2630Zh0, this, null), 2);
        this.n = wxC;
        return wxC;
    }

    public final void j() {
        X7 x7;
        String str;
        if (this.i == 1 || (x7 = this.j) == null || (str = x7.b) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!str.equals(this.s) || jCurrentTimeMillis - this.t >= 60000) {
            this.s = str;
            this.t = jCurrentTimeMillis;
            try {
                C2630Zh0 c2630Zh0 = this.d;
                if (c2630Zh0 != null) {
                    c2630Zh0.g(str);
                }
            } catch (Throwable unused) {
            }
        }
        String str2 = this.q;
        if (str2 != null) {
            this.q = null;
            this.e.k(str2);
        }
        if (this.v) {
            this.v = false;
            C7398rW2 c7398rW2 = this.g;
            if (c7398rW2 != null) {
                try {
                    ((InterfaceC0139Bi0) c7398rW2.R).k(this.h.a());
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
