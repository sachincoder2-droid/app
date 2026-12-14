package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8840wu extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8840wu(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        Object nu6;
        Object nu7;
        Object nu8;
        Object nu9;
        Object nu10;
        Object nu11;
        Object nu12;
        Object nu13;
        switch (this.P) {
            case 0:
                try {
                    nu1 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                return Boolean.valueOf(!(nu1 instanceof NU1));
            case 1:
                try {
                    nu2 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                return Boolean.valueOf(!(nu2 instanceof NU1));
            case 2:
                try {
                    nu3 = new JSONArray((String) obj);
                    break;
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                return Boolean.valueOf(!(nu3 instanceof NU1));
            case 3:
                try {
                    nu4 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th4) {
                    nu4 = new NU1(th4);
                }
                return Boolean.valueOf(!(nu4 instanceof NU1));
            case 4:
                try {
                    nu5 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th5) {
                    nu5 = new NU1(th5);
                }
                return Boolean.valueOf(!(nu5 instanceof NU1));
            case 5:
                try {
                    nu6 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th6) {
                    nu6 = new NU1(th6);
                }
                return Boolean.valueOf(!(nu6 instanceof NU1));
            case 6:
                try {
                    nu7 = Boolean.valueOf(new JSONObject((String) obj).has("payload"));
                    break;
                } catch (Throwable th7) {
                    nu7 = new NU1(th7);
                }
                Object obj2 = Boolean.FALSE;
                if (nu7 instanceof NU1) {
                    nu7 = obj2;
                }
                return (Boolean) nu7;
            case 7:
                try {
                    nu8 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th8) {
                    nu8 = new NU1(th8);
                }
                return Boolean.valueOf(!(nu8 instanceof NU1));
            case 8:
                try {
                    nu9 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th9) {
                    nu9 = new NU1(th9);
                }
                return Boolean.valueOf(!(nu9 instanceof NU1));
            case 9:
                try {
                    AbstractC3806e6.c((String) obj);
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 10:
                try {
                    new JSONObject((String) obj);
                    nu10 = Boolean.TRUE;
                    break;
                } catch (Throwable th10) {
                    nu10 = new NU1(th10);
                }
                Object obj3 = Boolean.FALSE;
                if (nu10 instanceof NU1) {
                    nu10 = obj3;
                }
                return (Boolean) nu10;
            case 11:
                try {
                    new JSONObject((String) obj);
                    nu11 = Boolean.TRUE;
                    break;
                } catch (Throwable th11) {
                    nu11 = new NU1(th11);
                }
                Object obj4 = Boolean.FALSE;
                if (nu11 instanceof NU1) {
                    nu11 = obj4;
                }
                return (Boolean) nu11;
            case 12:
                try {
                    nu12 = new JSONObject((String) obj);
                    break;
                } catch (Throwable th12) {
                    nu12 = new NU1(th12);
                }
                return Boolean.valueOf(!(nu12 instanceof NU1));
            case TYPE_UINT32_VALUE:
                try {
                    nu13 = new JSONArray((String) obj);
                    break;
                } catch (Throwable th13) {
                    nu13 = new NU1(th13);
                }
                return Boolean.valueOf(!(nu13 instanceof NU1));
            default:
                C1586Pg0 c1586Pg0 = (C1586Pg0) obj;
                return "'" + c1586Pg0.a() + "' " + c1586Pg0.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8840wu(IY iy) {
        super(1);
        this.P = 14;
    }
}
