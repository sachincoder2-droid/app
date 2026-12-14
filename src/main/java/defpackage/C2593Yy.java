package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* JADX INFO: renamed from: Yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2593Yy extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public Object T;
    public C1865Ry U;
    public C4682hN V;
    public YO1 W;
    public C5766lQ1 X;
    public int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ C5109iz a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2593Yy(int i, C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = i;
        this.a0 = c5109iz;
        this.b0 = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2593Yy) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2593Yy(this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0189 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x018a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0191  */
    /* JADX WARN: Code duplicated, block: B:45:0x019a  */
    /* JADX WARN: Code duplicated, block: B:47:0x019f  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        int i;
        Object objA;
        C6014mL1 c6014mL1;
        C1865Ry c1865Ry;
        C4682hN c4682hNA;
        YO1 yo1J;
        C5766lQ1 c5766lQ1;
        C5766lQ1 c5766lQ2;
        C1303Mn1 c1303Mn1;
        C2489Xy c2489Xy;
        int i2;
        C1303Mn1 c1303Mn2;
        C2489Xy c2489Xy2;
        C5766lQ1 c5766lQ3;
        C6819pL2 c6819pL2;
        XU xu = XU.O;
        int i3 = this.Y;
        String str = this.b0;
        C5109iz c5109iz = this.a0;
        if (i3 == 0) {
            Gg3.i(obj);
            i = AbstractC9316yf3.i(this.Z, 1, 60);
            this.S = i;
            this.Y = 1;
            objA = C5109iz.a(c5109iz, this);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i = this.S;
                    c5766lQ2 = this.X;
                    yo1J = this.W;
                    c4682hNA = this.V;
                    c1865Ry = this.U;
                    c6014mL1 = (C6014mL1) this.T;
                    try {
                        Gg3.i(obj);
                        i2 = i;
                        YO1 yo1 = yo1J;
                        C4682hN c4682hN = c4682hNA;
                        C1865Ry c1865Ry2 = c1865Ry;
                        C6014mL1 c6014mL2 = c6014mL1;
                        c1303Mn2 = C1303Mn1.P;
                        c2489Xy2 = new C2489Xy(yo1, c5766lQ2, this.a0, c6014mL2, c1865Ry2, c4682hN, null);
                        this.T = c5766lQ2;
                        this.U = null;
                        this.V = null;
                        this.W = null;
                        this.X = null;
                        this.S = i2;
                        this.Y = 3;
                        if (AbstractC5030if3.h(c1303Mn2, c2489Xy2, this) == xu) {
                            return xu;
                        }
                        c5766lQ3 = c5766lQ2;
                    } catch (Throwable th) {
                        th = th;
                        c5766lQ1 = c5766lQ2;
                        YO1 yo2 = yo1J;
                        C4682hN c4682hN2 = c4682hNA;
                        C1865Ry c1865Ry3 = c1865Ry;
                        C6014mL1 c6014mL3 = c6014mL1;
                        c1303Mn1 = C1303Mn1.P;
                        c2489Xy = new C2489Xy(yo2, c5766lQ1, this.a0, c6014mL3, c1865Ry3, c4682hN2, null);
                        this.T = th;
                        this.U = null;
                        this.V = null;
                        this.W = null;
                        this.X = null;
                        this.Y = 4;
                        if (AbstractC5030if3.h(c1303Mn1, c2489Xy, this) == xu) {
                            return xu;
                        }
                        throw th;
                    }
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.T;
                        Gg3.i(obj);
                        throw th2;
                    }
                    i2 = this.S;
                    c5766lQ3 = (C5766lQ1) this.T;
                    Gg3.i(obj);
                }
                c6819pL2 = (C6819pL2) c5766lQ3.O;
                if (c6819pL2 == null) {
                    return new C1761Qy("Video save hua ya nahi, confirm nahi kar paayi — gallery me dekh lo.", null, false);
                }
                if (c6819pL2.c != 0) {
                    return new C1761Qy("Video record karte waqt kuch gadbad ho gayi.", null, false);
                }
                c5109iz.getClass();
                return new C1761Qy(AbstractC0707Gu0.l(i2, C5109iz.d(str), " camera se ", " second ka video record karke gallery (Movies/Maya) me save kar diya 🎥"), c6819pL2.b.a.toString(), true);
            }
            i = this.S;
            Gg3.i(obj);
            objA = obj;
        }
        c6014mL1 = (C6014mL1) objA;
        if (c6014mL1 == null) {
            c5109iz.getClass();
            return new C1761Qy("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        c1865Ry = new C1865Ry(0);
        c1865Ry.P.g(EnumC3344cN0.S);
        C2485Xx c2485Xx = VO1.f0;
        C7398rW2 c7398rW2A = C2645Zl.a();
        AW2 aw2H = AW2.h(C6129mm.d);
        C1194Lm c1194Lm = (C1194Lm) c7398rW2A.P;
        if (c1194Lm == null) {
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }
        C6956pr2 c6956pr2 = new C6956pr2(4);
        c6956pr2.P = c1194Lm.a;
        c6956pr2.Q = c1194Lm.b;
        c6956pr2.R = c1194Lm.c;
        c6956pr2.S = Integer.valueOf(c1194Lm.d);
        c6956pr2.P = aw2H;
        c7398rW2A.P = c6956pr2.d();
        VO1 vo1 = new VO1(c7398rW2A.d(), c2485Xx, c2485Xx);
        C3338cL2 c3338cL2K = C3338cL2.K(vo1);
        try {
            c6014mL1.e();
            c6014mL1.a(c1865Ry, C5109iz.b(c5109iz, str), c3338cL2K);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AbstractC6079mb1.f("Maya_", C5109iz.c(c5109iz), "_", C5109iz.d(str), ".mp4"));
            contentValues.put("mime_type", "video/mp4");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Movies/Maya");
            }
            Context context = c5109iz.a;
            LS1 ls1 = new LS1(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            ((C8890x5) ls1.O).f = contentValues;
            C9572zd1 c9572zd1C = ls1.c();
            c4682hNA = Th3.a();
            yo1J = new C8890x5(context, vo1, c9572zd1C).J(AbstractC4986iW.i(context), new C2281Vy(c4682hNA, 0));
            C5766lQ1 c5766lQ4 = new C5766lQ1();
            long j = ((long) i) * 1000;
            try {
                this.T = c6014mL1;
                this.U = c1865Ry;
                this.V = c4682hNA;
                this.W = yo1J;
                this.X = c5766lQ4;
                this.S = i;
                this.Y = 2;
                if (R03.b(j, this) == xu) {
                    return xu;
                }
                c5766lQ2 = c5766lQ4;
                i2 = i;
                YO1 yo3 = yo1J;
                C4682hN c4682hN3 = c4682hNA;
                C1865Ry c1865Ry4 = c1865Ry;
                C6014mL1 c6014mL4 = c6014mL1;
                c1303Mn2 = C1303Mn1.P;
                c2489Xy2 = new C2489Xy(yo3, c5766lQ2, this.a0, c6014mL4, c1865Ry4, c4682hN3, null);
                this.T = c5766lQ2;
                this.U = null;
                this.V = null;
                this.W = null;
                this.X = null;
                this.S = i2;
                this.Y = 3;
                if (AbstractC5030if3.h(c1303Mn2, c2489Xy2, this) == xu) {
                    return xu;
                }
                c5766lQ3 = c5766lQ2;
                c6819pL2 = (C6819pL2) c5766lQ3.O;
                if (c6819pL2 == null) {
                    return new C1761Qy("Video save hua ya nahi, confirm nahi kar paayi — gallery me dekh lo.", null, false);
                }
                if (c6819pL2.c != 0) {
                    return new C1761Qy("Video record karte waqt kuch gadbad ho gayi.", null, false);
                }
                c5109iz.getClass();
                return new C1761Qy(AbstractC0707Gu0.l(i2, C5109iz.d(str), " camera se ", " second ka video record karke gallery (Movies/Maya) me save kar diya 🎥"), c6819pL2.b.a.toString(), true);
            } catch (Throwable th3) {
                th = th3;
                c5766lQ1 = c5766lQ4;
                YO1 yo4 = yo1J;
                C4682hN c4682hN4 = c4682hNA;
                C1865Ry c1865Ry5 = c1865Ry;
                C6014mL1 c6014mL5 = c6014mL1;
                c1303Mn1 = C1303Mn1.P;
                c2489Xy = new C2489Xy(yo4, c5766lQ1, this.a0, c6014mL5, c1865Ry5, c4682hN4, null);
                this.T = th;
                this.U = null;
                this.V = null;
                this.W = null;
                this.X = null;
                this.Y = 4;
                if (AbstractC5030if3.h(c1303Mn1, c2489Xy, this) == xu) {
                    return xu;
                }
                throw th;
            }
        } catch (Exception e) {
            c1865Ry.c();
            c5109iz.getClass();
            String strD = C5109iz.d(str);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new C1761Qy(AbstractC7055qD2.k(strD, " camera khul nahi paya (", message, ")."), null, false);
        }
    }
}
