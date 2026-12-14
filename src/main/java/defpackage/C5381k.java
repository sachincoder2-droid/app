package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.io.File;
import java.io.Serializable;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5381k extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Serializable S;
    public String T;
    public ContentResolver U;
    public String V;
    public int W;
    public int X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5381k(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.Y = context;
        this.Z = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5381k) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5381k(interfaceC4174fU, this.Y, this.Z);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0102 A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:55:0x00fe, B:57:0x0102, B:78:0x0187), top: B:86:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156 A[PHI: r0
  0x0156: PHI (r0v38 int) = (r0v37 int), (r0v43 int) binds: [B:63:0x0134, B:68:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0187 A[Catch: all -> 0x0184, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:55:0x00fe, B:57:0x0102, B:78:0x0187), top: B:86:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:80:0x018a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String str;
        String str2;
        ContentResolver contentResolver;
        String str3;
        int i;
        String str4;
        ContentResolver contentResolver2;
        String str5;
        String str6;
        C1303Mn1 c1303Mn1;
        C5113j c5113j;
        int i2;
        C1303Mn1 c1303Mn2;
        C5113j c5113j2;
        Object objV;
        boolean z;
        XU xu = XU.O;
        int i3 = this.X;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                int i5 = this.W;
                str3 = this.V;
                contentResolver = this.U;
                str2 = this.T;
                str = (String) this.S;
                try {
                    Gg3.i(obj);
                    i = i5;
                    try {
                        Settings.Secure.putString(contentResolver, str3, N73.d(Settings.Secure.getString(contentResolver, str3), str, str2));
                        Settings.Secure.putInt(contentResolver, "accessibility_enabled", 1);
                        i2 = 1;
                    } catch (Exception e) {
                        e = e;
                        str4 = str3;
                        contentResolver2 = contentResolver;
                        str5 = str2;
                        str6 = str;
                        try {
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("A11Y restart write failed: ".concat(e.getClass().getSimpleName()));
                            if (i != 0) {
                                c1303Mn2 = C1303Mn1.P;
                                c5113j2 = new C5113j(contentResolver2, str4, str6, str5, null);
                                this.S = null;
                                this.T = null;
                                this.U = null;
                                this.V = null;
                                this.W = 0;
                                this.X = 3;
                                if (AbstractC5030if3.h(c1303Mn2, c5113j2, this) == xu) {
                                    return xu;
                                }
                            }
                            i2 = 0;
                        } catch (Throwable th) {
                            th = th;
                            i4 = i;
                            if (i4 != 0) {
                                throw th;
                            }
                            c1303Mn1 = C1303Mn1.P;
                            c5113j = new C5113j(contentResolver2, str4, str6, str5, null);
                            this.S = th;
                            this.T = null;
                            this.U = null;
                            this.V = null;
                            this.X = 4;
                            if (AbstractC5030if3.h(c1303Mn1, c5113j, this) == xu) {
                                return xu;
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i4 = i;
                        str4 = str3;
                        contentResolver2 = contentResolver;
                        str5 = str2;
                        str6 = str;
                        if (i4 != 0) {
                            throw th;
                        }
                        c1303Mn1 = C1303Mn1.P;
                        c5113j = new C5113j(contentResolver2, str4, str6, str5, null);
                        this.S = th;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.X = 4;
                        if (AbstractC5030if3.h(c1303Mn1, c5113j, this) == xu) {
                            return xu;
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = i5;
                    str4 = str3;
                    contentResolver2 = contentResolver;
                    str5 = str2;
                    str6 = str;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("A11Y restart write failed: ".concat(e.getClass().getSimpleName()));
                    if (i != 0) {
                        c1303Mn2 = C1303Mn1.P;
                        c5113j2 = new C5113j(contentResolver2, str4, str6, str5, null);
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = 0;
                        this.X = 3;
                        if (AbstractC5030if3.h(c1303Mn2, c5113j2, this) == xu) {
                            return xu;
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = i2;
                        this.X = 5;
                        objV = C6536oI.v(4000L, this);
                        if (objV == xu) {
                            return xu;
                        }
                        if (((Boolean) objV).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("A11Y restart why=" + this.Z + " wrote=" + (i2 != 0) + " back=" + z);
                    return Boolean.valueOf(z);
                } catch (Throwable th3) {
                    th = th3;
                    i4 = i5;
                    str4 = str3;
                    contentResolver2 = contentResolver;
                    str5 = str2;
                    str6 = str;
                    if (i4 != 0) {
                        throw th;
                    }
                    c1303Mn1 = C1303Mn1.P;
                    c5113j = new C5113j(contentResolver2, str4, str6, str5, null);
                    this.S = th;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.X = 4;
                    if (AbstractC5030if3.h(c1303Mn1, c5113j, this) == xu) {
                        return xu;
                    }
                    throw th;
                }
                if (i2 != 0) {
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.W = i2;
                    this.X = 5;
                    objV = C6536oI.v(4000L, this);
                    if (objV == xu) {
                        return xu;
                    }
                } else {
                    z = false;
                }
            } else if (i3 == 2 || i3 == 3) {
                i2 = this.W;
                Gg3.i(obj);
                if (i2 != 0) {
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.W = i2;
                    this.X = 5;
                    objV = C6536oI.v(4000L, this);
                    if (objV == xu) {
                        return xu;
                    }
                } else {
                    z = false;
                }
            } else {
                if (i3 == 4) {
                    Throwable th4 = (Throwable) this.S;
                    Gg3.i(obj);
                    throw th4;
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.W;
                Gg3.i(obj);
                objV = obj;
            }
            if (((Boolean) objV).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            Gg3.i(obj);
            if (this.Y.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                return Boolean.FALSE;
            }
            C3775e c3775e = C3775e.a;
            if (C3775e.l(this.Y) != EnumC6721p.Q) {
                return Boolean.FALSE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - C6536oI.R < 30000) {
                return Boolean.FALSE;
            }
            C6536oI.R = jCurrentTimeMillis;
            C5911ly1 c5911ly1S = C6536oI.s(this.Y);
            str = (String) c5911ly1S.O;
            str2 = (String) c5911ly1S.P;
            contentResolver = this.Y.getContentResolver();
            str3 = "enabled_accessibility_services";
            try {
                Settings.Secure.putString(contentResolver, "enabled_accessibility_services", N73.e(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2));
                try {
                    this.S = str;
                    this.T = str2;
                    this.U = contentResolver;
                    this.V = "enabled_accessibility_services";
                    this.W = 1;
                    this.X = 1;
                    if (R03.b(700L, this) == xu) {
                        return xu;
                    }
                    i = 1;
                    Settings.Secure.putString(contentResolver, str3, N73.d(Settings.Secure.getString(contentResolver, str3), str, str2));
                    Settings.Secure.putInt(contentResolver, "accessibility_enabled", 1);
                    i2 = 1;
                    if (i2 != 0) {
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = i2;
                        this.X = 5;
                        objV = C6536oI.v(4000L, this);
                        if (objV == xu) {
                            return xu;
                        }
                        if (((Boolean) objV).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } catch (Exception e3) {
                    e = e3;
                    i = 1;
                    str4 = str3;
                    contentResolver2 = contentResolver;
                    str5 = str2;
                    str6 = str;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("A11Y restart write failed: ".concat(e.getClass().getSimpleName()));
                    if (i != 0) {
                        c1303Mn2 = C1303Mn1.P;
                        c5113j2 = new C5113j(contentResolver2, str4, str6, str5, null);
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = 0;
                        this.X = 3;
                        if (AbstractC5030if3.h(c1303Mn2, c5113j2, this) == xu) {
                            return xu;
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = null;
                        this.W = i2;
                        this.X = 5;
                        objV = C6536oI.v(4000L, this);
                        if (objV == xu) {
                            return xu;
                        }
                        if (((Boolean) objV).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    File file5 = AbstractC3806e6.a;
                    if (i2 != 0) {
                    }
                    AbstractC3806e6.c("A11Y restart why=" + this.Z + " wrote=" + (i2 != 0) + " back=" + z);
                    return Boolean.valueOf(z);
                } catch (Throwable th5) {
                    th = th5;
                    i4 = 1;
                    str4 = str3;
                    contentResolver2 = contentResolver;
                    str5 = str2;
                    str6 = str;
                    if (i4 != 0) {
                        throw th;
                    }
                    c1303Mn1 = C1303Mn1.P;
                    c5113j = new C5113j(contentResolver2, str4, str6, str5, null);
                    this.S = th;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.X = 4;
                    if (AbstractC5030if3.h(c1303Mn1, c5113j, this) == xu) {
                        return xu;
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                i = 0;
            } catch (Throwable th6) {
                th = th6;
            }
        }
        File file6 = AbstractC3806e6.a;
        if (i2 != 0) {
        }
        AbstractC3806e6.c("A11Y restart why=" + this.Z + " wrote=" + (i2 != 0) + " back=" + z);
        return Boolean.valueOf(z);
    }
}
