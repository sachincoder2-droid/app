package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.termux.TermuxPermissionActivity;
import java.io.File;

/* JADX INFO: renamed from: Dx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0409Dx2 {
    public static final C0409Dx2 a = new C0409Dx2();
    public static final C0772Hk1 b = AbstractC9162y53.a();
    public static volatile C4682hN c;
    public static volatile int d;

    public static Activity a(Context context) {
        for (int i = 0; i < 12; i++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static boolean d(Context context, Intent intent) {
        Object nu1;
        try {
            context.startActivity(intent.addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    public static boolean e(Context context) {
        Object nu1;
        Activity activityA = a(context);
        if (activityA == null) {
            return false;
        }
        try {
            nu1 = Boolean.valueOf(activityA.shouldShowRequestPermissionRationale("com.termux.permission.RUN_COMMAND"));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static boolean g(Context context) {
        Object nu1;
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Termux setup", "mkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings"));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = !(nu1 instanceof NU1);
        C1556Oy2 c1556Oy2 = C1556Oy2.a;
        boolean zK = C1556Oy2.k(context);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("TERMUX external-apps line staged copied=" + z + " opened=" + zK);
        return z && zK;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f A[Catch: all -> 0x00af, TRY_ENTER, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[Catch: all -> 0x00af, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b6 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed A[Catch: all -> 0x00af, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7 A[Catch: all -> 0x00af, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:33:0x0094, B:36:0x009f, B:38:0x00a5, B:42:0x00b6, B:47:0x00e8, B:49:0x00ed, B:51:0x00f7, B:53:0x00fd, B:54:0x0117, B:46:0x00e2, B:30:0x0080, B:43:0x00c2), top: B:103:0x0080, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0133  */
    /* JADX WARN: Code duplicated, block: B:60:0x0143 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x015a  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x016e A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0178 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:76:0x0179 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x0188  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x018b A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0190 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:89:0x019a A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003e, B:58:0x0138, B:60:0x0143, B:62:0x014d, B:81:0x0182, B:87:0x0192, B:89:0x019a, B:91:0x019f, B:85:0x018b, B:86:0x0190, B:67:0x015b, B:70:0x0166, B:73:0x016e, B:76:0x0179, B:79:0x017e), top: B:99:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:90:0x019e  */
    public final Object b(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8855wx2 c8855wx2;
        Context context2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C1033Jx2 c1033Jx2;
        AbstractC1344Mx2 abstractC1344Mx2T;
        C4682hN c4682hNA;
        long jElapsedRealtime;
        Object nu1;
        C1033Jx2 c1033Jx3;
        Context context3;
        long j;
        Throwable thA;
        String message;
        C0617Fx2 c0617Fx2;
        long jElapsedRealtime2;
        C0617Fx2 c0617Fx2A;
        int iCheckSelfPermission;
        int i;
        C0617Fx2 c0617Fx2A2;
        C1137Kx2 c1137Kx2;
        long j2;
        long j3;
        if (interfaceC4174fU instanceof C8855wx2) {
            c8855wx2 = (C8855wx2) interfaceC4174fU;
            int i2 = c8855wx2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8855wx2.X = i2 - Integer.MIN_VALUE;
            } else {
                c8855wx2 = new C8855wx2(this, interfaceC4174fU);
            }
        } else {
            c8855wx2 = new C8855wx2(this, interfaceC4174fU);
        }
        Object objH = c8855wx2.V;
        XU xu = XU.O;
        int i3 = c8855wx2.X;
        AbstractC1344Mx2 abstractC1344Mx2 = C1137Kx2.c;
        C1137Kx2 c1137Kx3 = C1137Kx2.e;
        try {
            if (i3 == 0) {
                Gg3.i(objH);
                C0772Hk1 c0772Hk1 = b;
                context2 = context;
                c8855wx2.R = context2;
                c8855wx2.S = c0772Hk1;
                c8855wx2.X = 1;
                if (c0772Hk1.d(c8855wx2, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c8855wx2.U;
                        C1033Jx2 c1033Jx4 = c8855wx2.T;
                        interfaceC0460Ek2 = c8855wx2.S;
                        context3 = c8855wx2.R;
                        try {
                            Gg3.i(objH);
                            c1033Jx3 = c1033Jx4;
                            c0617Fx2 = (C0617Fx2) objH;
                            c = null;
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                            if (c0617Fx2 != null) {
                                c0617Fx2A = C0617Fx2.a(c0617Fx2, d, 15);
                            } else {
                                c0617Fx2A = null;
                            }
                            iCheckSelfPermission = context3.checkSelfPermission("com.termux.permission.RUN_COMMAND");
                            i = 0;
                            if (iCheckSelfPermission == 0) {
                                abstractC1344Mx2 = c1137Kx3;
                            } else if (c0617Fx2A != null) {
                                c0617Fx2A2 = C0617Fx2.a(c0617Fx2A, 0, 30);
                                if (c0617Fx2A2.a) {
                                    abstractC1344Mx2 = c1137Kx3;
                                } else {
                                    c1137Kx2 = C1137Kx2.d;
                                    if (c0617Fx2A2.d) {
                                        abstractC1344Mx2 = c1137Kx2;
                                    } else {
                                        j2 = c0617Fx2A2.b;
                                        abstractC1344Mx2 = C1137Kx2.b;
                                        if (j2 < 900 && !c0617Fx2A2.c && c0617Fx2A2.e <= 0) {
                                            abstractC1344Mx2 = c1137Kx2;
                                        }
                                    }
                                }
                            }
                            if (!abstractC1344Mx2.equals(c1137Kx3)) {
                                if (c0617Fx2A != null) {
                                    i = d + 1;
                                } else {
                                    i = d;
                                }
                            }
                            d = i;
                            File file = AbstractC3806e6.a;
                            if (c0617Fx2A != null) {
                                j3 = c0617Fx2A.b;
                            } else {
                                j3 = jElapsedRealtime2;
                            }
                            AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2, j3, c1033Jx3, c0617Fx2A));
                            interfaceC0460Ek1 = interfaceC0460Ek2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            return abstractC1344Mx2;
                        } catch (Throwable th) {
                            th = th;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            throw th;
                        }
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek3 = c8855wx2.S;
                    Context context4 = c8855wx2.R;
                    try {
                        Gg3.i(objH);
                        interfaceC0460Ek1 = interfaceC0460Ek3;
                        context2 = context4;
                        c1033Jx2 = (C1033Jx2) objH;
                        abstractC1344Mx2T = C0675Gm0.t(c1033Jx2);
                        if (abstractC1344Mx2T != null) {
                            if (!abstractC1344Mx2T.equals(c1137Kx3)) {
                                File file2 = AbstractC3806e6.a;
                                AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2T, 0L, c1033Jx2, null));
                            }
                            abstractC1344Mx2 = abstractC1344Mx2T;
                        } else {
                            c4682hNA = Th3.a();
                            c = c4682hNA;
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            try {
                                context2.startActivity(new Intent(context2, (Class<?>) TermuxPermissionActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                                nu1 = UG2.a;
                            } catch (Throwable th2) {
                                nu1 = new NU1(th2);
                            }
                            if (nu1 instanceof NU1) {
                                c = null;
                                File file3 = AbstractC3806e6.a;
                                thA = OU1.a(nu1);
                                if (thA != null) {
                                    message = thA.getMessage();
                                } else {
                                    message = null;
                                }
                                AbstractC3806e6.c("TERMUX permission dialog could not start: " + message);
                                AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2, 0L, c1033Jx2, null));
                            } else {
                                C9123xx2 c9123xx2 = new C9123xx2(c4682hNA, null);
                                c8855wx2.R = context2;
                                c8855wx2.S = interfaceC0460Ek1;
                                c8855wx2.T = c1033Jx2;
                                c8855wx2.U = jElapsedRealtime;
                                c8855wx2.X = 3;
                                objH = AbstractC6885pb3.q(45000L, c9123xx2, c8855wx2);
                                if (objH == xu) {
                                    return xu;
                                }
                                c1033Jx3 = c1033Jx2;
                                context3 = context2;
                                j = jElapsedRealtime;
                                interfaceC0460Ek2 = interfaceC0460Ek1;
                                c0617Fx2 = (C0617Fx2) objH;
                                c = null;
                                jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                                if (c0617Fx2 != null) {
                                    c0617Fx2A = C0617Fx2.a(c0617Fx2, d, 15);
                                } else {
                                    c0617Fx2A = null;
                                }
                                iCheckSelfPermission = context3.checkSelfPermission("com.termux.permission.RUN_COMMAND");
                                i = 0;
                                if (iCheckSelfPermission == 0) {
                                    abstractC1344Mx2 = c1137Kx3;
                                } else if (c0617Fx2A != null) {
                                    c0617Fx2A2 = C0617Fx2.a(c0617Fx2A, 0, 30);
                                    if (c0617Fx2A2.a) {
                                        abstractC1344Mx2 = c1137Kx3;
                                    } else {
                                        c1137Kx2 = C1137Kx2.d;
                                        if (c0617Fx2A2.d) {
                                            abstractC1344Mx2 = c1137Kx2;
                                        } else {
                                            j2 = c0617Fx2A2.b;
                                            abstractC1344Mx2 = C1137Kx2.b;
                                            if (j2 < 900) {
                                                abstractC1344Mx2 = c1137Kx2;
                                            }
                                        }
                                    }
                                }
                                if (!abstractC1344Mx2.equals(c1137Kx3)) {
                                    if (c0617Fx2A != null) {
                                        i = d + 1;
                                    } else {
                                        i = d;
                                    }
                                }
                                d = i;
                                File file4 = AbstractC3806e6.a;
                                if (c0617Fx2A != null) {
                                    j3 = c0617Fx2A.b;
                                } else {
                                    j3 = jElapsedRealtime2;
                                }
                                AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2, j3, c1033Jx3, c0617Fx2A));
                                interfaceC0460Ek1 = interfaceC0460Ek2;
                            }
                        }
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return abstractC1344Mx2;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC0460Ek2 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek4 = c8855wx2.S;
                Context context5 = c8855wx2.R;
                Gg3.i(objH);
                interfaceC0460Ek1 = interfaceC0460Ek4;
                context2 = context5;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C9391yx2 c9391yx2 = new C9391yx2(context2, null);
            c8855wx2.R = context2;
            c8855wx2.S = interfaceC0460Ek1;
            c8855wx2.X = 2;
            objH = AbstractC5030if3.h(executorC8203uX, c9391yx2, c8855wx2);
            if (objH == xu) {
                return xu;
            }
            c1033Jx2 = (C1033Jx2) objH;
            abstractC1344Mx2T = C0675Gm0.t(c1033Jx2);
            if (abstractC1344Mx2T != null) {
                if (!abstractC1344Mx2T.equals(c1137Kx3)) {
                    File file5 = AbstractC3806e6.a;
                    AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2T, 0L, c1033Jx2, null));
                }
                abstractC1344Mx2 = abstractC1344Mx2T;
            } else {
                c4682hNA = Th3.a();
                c = c4682hNA;
                jElapsedRealtime = SystemClock.elapsedRealtime();
                context2.startActivity(new Intent(context2, (Class<?>) TermuxPermissionActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                nu1 = UG2.a;
                if (nu1 instanceof NU1) {
                    c = null;
                    File file6 = AbstractC3806e6.a;
                    thA = OU1.a(nu1);
                    if (thA != null) {
                        message = thA.getMessage();
                    } else {
                        message = null;
                    }
                    AbstractC3806e6.c("TERMUX permission dialog could not start: " + message);
                    AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2, 0L, c1033Jx2, null));
                } else {
                    C9123xx2 c9123xx3 = new C9123xx2(c4682hNA, null);
                    c8855wx2.R = context2;
                    c8855wx2.S = interfaceC0460Ek1;
                    c8855wx2.T = c1033Jx2;
                    c8855wx2.U = jElapsedRealtime;
                    c8855wx2.X = 3;
                    objH = AbstractC6885pb3.q(45000L, c9123xx3, c8855wx2);
                    if (objH == xu) {
                        return xu;
                    }
                    c1033Jx3 = c1033Jx2;
                    context3 = context2;
                    j = jElapsedRealtime;
                    interfaceC0460Ek2 = interfaceC0460Ek1;
                    c0617Fx2 = (C0617Fx2) objH;
                    c = null;
                    jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                    if (c0617Fx2 != null) {
                        c0617Fx2A = C0617Fx2.a(c0617Fx2, d, 15);
                    } else {
                        c0617Fx2A = null;
                    }
                    iCheckSelfPermission = context3.checkSelfPermission("com.termux.permission.RUN_COMMAND");
                    i = 0;
                    if (iCheckSelfPermission == 0) {
                        abstractC1344Mx2 = c1137Kx3;
                    } else if (c0617Fx2A != null) {
                        c0617Fx2A2 = C0617Fx2.a(c0617Fx2A, 0, 30);
                        if (c0617Fx2A2.a) {
                            abstractC1344Mx2 = c1137Kx3;
                        } else {
                            c1137Kx2 = C1137Kx2.d;
                            if (c0617Fx2A2.d) {
                                abstractC1344Mx2 = c1137Kx2;
                            } else {
                                j2 = c0617Fx2A2.b;
                                abstractC1344Mx2 = C1137Kx2.b;
                                if (j2 < 900) {
                                    abstractC1344Mx2 = c1137Kx2;
                                }
                            }
                        }
                    }
                    if (!abstractC1344Mx2.equals(c1137Kx3)) {
                        if (c0617Fx2A != null) {
                            i = d + 1;
                        } else {
                            i = d;
                        }
                    }
                    d = i;
                    File file7 = AbstractC3806e6.a;
                    if (c0617Fx2A != null) {
                        j3 = c0617Fx2A.b;
                    } else {
                        j3 = jElapsedRealtime2;
                    }
                    AbstractC3806e6.c(C0675Gm0.b0("asked", abstractC1344Mx2, j3, c1033Jx3, c0617Fx2A));
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                }
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return abstractC1344Mx2;
        } catch (Throwable th4) {
            th = th4;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) {
        C9659zx2 c9659zx2;
        long j;
        AbstractC0929Ix2 c0825Hx2;
        if (interfaceC4174fU instanceof C9659zx2) {
            c9659zx2 = (C9659zx2) interfaceC4174fU;
            int i = c9659zx2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9659zx2.U = i - Integer.MIN_VALUE;
            } else {
                c9659zx2 = new C9659zx2(this, interfaceC4174fU);
            }
        } else {
            c9659zx2 = new C9659zx2(this, interfaceC4174fU);
        }
        Object objH = c9659zx2.S;
        XU xu = XU.O;
        int i2 = c9659zx2.U;
        if (i2 == 0) {
            Gg3.i(objH);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0097Ax2 c0097Ax2 = new C0097Ax2(context, null);
            c9659zx2.R = jElapsedRealtime;
            c9659zx2.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c0097Ax2, c9659zx2);
            if (objH == xu) {
                return xu;
            }
            j = jElapsedRealtime;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c9659zx2.R;
            Gg3.i(objH);
        }
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) objH;
        if (abstractC0517Ey2 instanceof C9395yy2) {
            C9395yy2 c9395yy2 = (C9395yy2) abstractC0517Ey2;
            if (c9395yy2.a()) {
                c0825Hx2 = C0721Gx2.g;
            } else {
                LQ1 lq1 = AbstractC5644ky2.a;
                String str = (String) AbstractC6552oM.S(AbstractC5868ln2.S(AbstractC5868ln2.s0(AbstractC5644ky2.d(c9395yy2.b)).toString()));
                if (str == null) {
                    str = "";
                }
                c0825Hx2 = new C0825Hx2("exit code " + c9395yy2.c + ". " + str);
            }
        } else if (abstractC0517Ey2 instanceof C8055ty2) {
            c0825Hx2 = C0721Gx2.b;
        } else if (abstractC0517Ey2 instanceof C9127xy2) {
            c0825Hx2 = C0721Gx2.f;
        } else if (abstractC0517Ey2 instanceof C8591vy2) {
            c0825Hx2 = C0721Gx2.d;
        } else if (abstractC0517Ey2 instanceof C8859wy2) {
            c0825Hx2 = C0721Gx2.e;
        } else if (abstractC0517Ey2 instanceof C9663zy2) {
            C9663zy2 c9663zy2 = (C9663zy2) abstractC0517Ey2;
            String str2 = c9663zy2.b;
            if (AbstractC8011tn2.o(str2)) {
                str2 = "error " + c9663zy2.a;
            }
            c0825Hx2 = new C0825Hx2(str2);
        } else if (abstractC0517Ey2 instanceof C0101Ay2) {
            c0825Hx2 = new C0825Hx2(((C0101Ay2) abstractC0517Ey2).a);
        } else {
            if (!(abstractC0517Ey2 instanceof C0309Cy2 ? true : abstractC0517Ey2 instanceof C0205By2 ? true : abstractC0517Ey2 instanceof C0413Dy2 ? true : abstractC0517Ey2 instanceof C8323uy2)) {
                throw new C6288nN();
            }
            c0825Hx2 = C0721Gx2.c;
        }
        File file = AbstractC3806e6.a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
        StringBuilder sb = new StringBuilder("TERMUX check -> ");
        sb.append(c0825Hx2.a);
        sb.append(" in ");
        sb.append(jElapsedRealtime2);
        AbstractC0094Ax.y(sb, "ms");
        return c0825Hx2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0201Bx2 c0201Bx2;
        C0409Dx2 c0409Dx2;
        if (interfaceC4174fU instanceof C0201Bx2) {
            c0201Bx2 = (C0201Bx2) interfaceC4174fU;
            int i = c0201Bx2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0201Bx2.V = i - Integer.MIN_VALUE;
            } else {
                c0201Bx2 = new C0201Bx2(this, interfaceC4174fU);
            }
        } else {
            c0201Bx2 = new C0201Bx2(this, interfaceC4174fU);
        }
        Object objH = c0201Bx2.T;
        XU xu = XU.O;
        int i2 = c0201Bx2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                context = c0201Bx2.S;
                c0409Dx2 = c0201Bx2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C0305Cx2 c0305Cx2 = new C0305Cx2(context, null);
        c0201Bx2.R = this;
        c0201Bx2.S = context;
        c0201Bx2.V = 1;
        objH = AbstractC5030if3.h(executorC8203uX, c0305Cx2, c0201Bx2);
        if (objH == xu) {
            return xu;
        }
        c0409Dx2 = this;
        if (((Boolean) objH).booleanValue()) {
            return C1137Kx2.e;
        }
        c0201Bx2.R = null;
        c0201Bx2.S = null;
        c0201Bx2.V = 2;
        objH = c0409Dx2.b(context, c0201Bx2);
        return objH == xu ? xu : objH;
    }
}
