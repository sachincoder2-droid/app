package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.util.Range;
import android.view.WindowManager;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class QJ implements InterfaceC5605kp {
    public boolean O;
    public final Object P;
    public final Object Q;
    public Object R;
    public Object S;
    public Object T;

    public QJ(C0467Em0 c0467Em0, InterfaceC2509Yd interfaceC2509Yd, C9307ye c9307ye) {
        this.T = c0467Em0;
        this.R = null;
        this.S = null;
        this.O = false;
        this.P = interfaceC2509Yd;
        this.Q = c9307ye;
    }

    public static final void b(QJ qj, boolean z) {
        JK jk;
        WindowManager.LayoutParams layoutParams;
        if (qj.O == z || (jk = (JK) qj.R) == null || (layoutParams = (WindowManager.LayoutParams) qj.S) == null) {
            return;
        }
        qj.O = z;
        jk.setCollapsed(z);
        qj.c(layoutParams, z);
        try {
            ((WindowManager) qj.Q).updateViewLayout(jk, layoutParams);
        } catch (Exception unused) {
        }
    }

    public void a() {
        if (!this.O) {
            try {
                ((OutputStream) this.Q).close();
            } catch (Throwable unused) {
            }
        }
        this.O = true;
        try {
            ((C0016Ad1) this.T).a.delete((Uri) this.P, null, null);
        } catch (Throwable unused2) {
        }
    }

    public void c(WindowManager.LayoutParams layoutParams, boolean z) {
        if (!z) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.gravity = 8388659;
            layoutParams.y = 0;
            return;
        }
        Context context = (Context) this.P;
        layoutParams.width = (int) (150 * context.getResources().getDisplayMetrics().density);
        layoutParams.height = (int) (40 * context.getResources().getDisplayMetrics().density);
        layoutParams.gravity = 49;
        layoutParams.y = (int) (38 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    public boolean d() {
        Object nu1;
        String string;
        String string2;
        String str;
        Object obj = this.P;
        Uri uri = (Uri) obj;
        OutputStream outputStream = (OutputStream) this.Q;
        C0016Ad1 c0016Ad1 = (C0016Ad1) this.T;
        try {
            this.O = true;
            outputStream.flush();
            outputStream.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_pending", (Integer) 0);
            try {
                nu1 = Boolean.valueOf(c0016Ad1.a.update(uri, contentValues, null, null) == 1);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            boolean zBooleanValue = ((Boolean) nu1).booleanValue();
            if (zBooleanValue) {
                try {
                    Cursor cursorQuery = c0016Ad1.a.query((Uri) obj, new String[]{"_display_name", "mime_type"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                string2 = cursorQuery.getString(0);
                                try {
                                    string = cursorQuery.getString(1);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        try {
                                            AbstractC8254uh3.a(cursorQuery, th);
                                            throw th3;
                                        } catch (Throwable unused) {
                                            string = null;
                                        }
                                    }
                                }
                            } else {
                                string2 = null;
                                string = null;
                            }
                            try {
                                AbstractC8254uh3.a(cursorQuery, null);
                            } catch (Throwable unused2) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            string2 = null;
                        }
                    } else {
                        string2 = null;
                        string = null;
                    }
                } catch (Throwable unused3) {
                }
                String str2 = (String) this.R;
                if (string == null) {
                    str = str2;
                } else {
                    str = AbstractC8011tn2.o(string) ^ true ? string : null;
                    if (str == null) {
                        str = str2;
                    }
                }
                LQ1 lq1 = AbstractC0817Hv2.a;
                c0016Ad1.d.add(new OX1(uri, str, AbstractC0817Hv2.d((String) this.S, str2) || AbstractC0817Hv2.d(string2, str)));
            }
            return zBooleanValue;
        } catch (IOException unused4) {
            return false;
        }
    }

    public void e(int i, byte[] bArr) throws IOException {
        try {
            ((OutputStream) this.Q).write(bArr, 0, i);
        } catch (IOException e) {
            String str = C0016Ad1.e;
            if (!Z03.g(e)) {
                throw e;
            }
            throw new C1544Ov2("no room");
        }
    }

    public void f(VQ vq) {
        EY2 ey2 = (EY2) ((C0467Em0) this.T).j.get((C9307ye) this.Q);
        if (ey2 != null) {
            ey2.q(vq);
        }
    }

    @Override // defpackage.InterfaceC5605kp
    public void i(VQ vq) {
        ((C0467Em0) this.T).m.post(new RunnableC2218Vi0((Object) this, (Object) vq, false, 16));
    }

    public QJ(Context context) {
        this.P = context;
        this.Q = (WindowManager) context.getSystemService("window");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public QJ(C8316ux c8316ux, C9124xy c9124xy) {
        Range range;
        InterfaceC7674sY2 c4744hc;
        this.O = false;
        this.T = new C7406rY2(this);
        this.P = c8316ux;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                range = (Range) c9124xy.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            } catch (AssertionError unused) {
                range = null;
            }
            if (range != null) {
                c4744hc = new C4744hc(c9124xy);
            } else {
                c4744hc = new C6666om0(c9124xy, 14);
            }
        } else {
            c4744hc = new C6666om0(c9124xy, 14);
        }
        this.S = c4744hc;
        C3981ek1 c3981ek1 = new C3981ek1(c4744hc.q(), c4744hc.w());
        this.Q = c3981ek1;
        c3981ek1.g();
        this.R = new C1807Rj1(new C1813Rl(c3981ek1.d(), c3981ek1.b(), c3981ek1.c(), c3981ek1.a()));
        c8316ux.a((C7406rY2) this.T);
    }

    public QJ(C0016Ad1 c0016Ad1, Uri uri, OutputStream outputStream, String str, String str2) {
        this.T = c0016Ad1;
        this.P = uri;
        this.Q = outputStream;
        this.R = str;
        this.S = str2;
    }
}
