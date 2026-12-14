package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.net.Socket;
import java.util.Objects;

/* JADX INFO: renamed from: kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5561kf implements InterfaceC2747a80 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public C5561kf(View view) {
        C5829lf c5829lf;
        this.a = -1;
        this.b = view;
        PorterDuff.Mode mode = C5829lf.b;
        synchronized (C5829lf.class) {
            try {
                if (C5829lf.c == null) {
                    C5829lf.b();
                }
                c5829lf = C5829lf.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = c5829lf;
    }

    @Override // defpackage.InterfaceC2747a80
    public void a(LT1 lt1) {
        Proxy.Type type = ((C5490kO1) this.c).b.b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(lt1.b);
        sb.append(' ');
        C5354jt0 c5354jt0 = lt1.a;
        if (c5354jt0.j || type != Proxy.Type.HTTP) {
            String strB = c5354jt0.b();
            String strD = c5354jt0.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(c5354jt0);
        }
        sb.append(" HTTP/1.1");
        q(lt1.c, sb.toString());
    }

    @Override // defpackage.InterfaceC2747a80
    public InterfaceC6656oj2 b(GU1 gu1) {
        if (!AbstractC4552gt0.a(gu1)) {
            return l(0L);
        }
        String strD = gu1.T.d("Transfer-Encoding");
        if (strD == null) {
            strD = null;
        }
        if ("chunked".equalsIgnoreCase(strD)) {
            C5354jt0 c5354jt0 = gu1.O.a;
            if (this.a == 4) {
                this.a = 5;
                return new C0803Hs0(this, c5354jt0);
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        long jK = AbstractC5471kJ2.k(gu1);
        if (jK != -1) {
            return l(jK);
        }
        if (this.a == 4) {
            this.a = 5;
            ((C5490kO1) this.c).k();
            return new C1011Js0(this);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // defpackage.InterfaceC2747a80
    public void c() {
        ((InterfaceC2365Wt) this.e).flush();
    }

    @Override // defpackage.InterfaceC2747a80
    public void cancel() {
        Socket socket = ((C5490kO1) this.c).c;
        if (socket != null) {
            AbstractC5471kJ2.e(socket);
        }
    }

    @Override // defpackage.InterfaceC2747a80
    public void d() {
        ((InterfaceC2365Wt) this.e).flush();
    }

    @Override // defpackage.InterfaceC2747a80
    public InterfaceC1564Pa2 e(LT1 lt1, long j) {
        AbstractC5952m63 abstractC5952m63 = lt1.d;
        if ("chunked".equalsIgnoreCase(lt1.c.d("Transfer-Encoding"))) {
            if (this.a == 1) {
                this.a = 2;
                return new C0699Gs0(this);
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.a == 1) {
            this.a = 2;
            return new ZX(this);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // defpackage.InterfaceC2747a80
    public long f(GU1 gu1) {
        if (!AbstractC4552gt0.a(gu1)) {
            return 0L;
        }
        String strD = gu1.T.d("Transfer-Encoding");
        if (strD == null) {
            strD = null;
        }
        if ("chunked".equalsIgnoreCase(strD)) {
            return -1L;
        }
        return AbstractC5471kJ2.k(gu1);
    }

    @Override // defpackage.InterfaceC2747a80
    public FU1 g(boolean z) throws IOException {
        C1704Qj2 c1704Qj2 = (C1704Qj2) this.f;
        int i = this.a;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        try {
            String strA0 = ((InterfaceC2469Xt) c1704Qj2.P).a0(c1704Qj2.O);
            c1704Qj2.O -= (long) strA0.length();
            C0991Jn0 c0991Jn0B = P53.b(strA0);
            int i2 = c0991Jn0B.P;
            FU1 fu1 = new FU1();
            fu1.b = (FM1) c0991Jn0B.Q;
            fu1.c = i2;
            fu1.d = (String) c0991Jn0B.R;
            fu1.f = c1704Qj2.f().f();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.a = 3;
                return fu1;
            }
            if (102 > i2 || i2 >= 200) {
                this.a = 4;
                return fu1;
            }
            this.a = 3;
            return fu1;
        } catch (EOFException e) {
            throw new IOException(AbstractC1329Mu.h("unexpected end of stream on ", ((C5490kO1) this.c).b.a.i.f()), e);
        }
    }

    @Override // defpackage.InterfaceC2747a80
    public C5490kO1 h() {
        return (C5490kO1) this.c;
    }

    public void i() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((XQ) this.d) != null) {
                if (((XQ) this.f) == null) {
                    this.f = new XQ();
                }
                XQ xq = (XQ) this.f;
                xq.c = null;
                xq.b = false;
                xq.d = null;
                xq.a = false;
                Field field = EL2.a;
                ColorStateList colorStateListG = AbstractC8694wL2.g(view);
                if (colorStateListG != null) {
                    xq.b = true;
                    xq.c = colorStateListG;
                }
                PorterDuff.Mode modeH = AbstractC8694wL2.h(view);
                if (modeH != null) {
                    xq.a = true;
                    xq.d = modeH;
                }
                if (xq.b || xq.a) {
                    C5829lf.c(background, xq, view.getDrawableState());
                    return;
                }
            }
            XQ xq2 = (XQ) this.e;
            if (xq2 != null) {
                C5829lf.c(background, xq2, view.getDrawableState());
                return;
            }
            XQ xq3 = (XQ) this.d;
            if (xq3 != null) {
                C5829lf.c(background, xq3, view.getDrawableState());
            }
        }
    }

    public C6929pl j() {
        String strJ = ((String) this.b) == null ? " mimeType" : "";
        if (((Integer) this.c) == null) {
            strJ = strJ.concat(" profile");
        }
        if (this.a == 0) {
            strJ = AbstractC3708dj.j(strJ, " inputTimebase");
        }
        if (((Integer) this.d) == null) {
            strJ = AbstractC3708dj.j(strJ, " bitrate");
        }
        if (((Integer) this.e) == null) {
            strJ = AbstractC3708dj.j(strJ, " sampleRate");
        }
        if (((Integer) this.f) == null) {
            strJ = AbstractC3708dj.j(strJ, " channelCount");
        }
        if (!strJ.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strJ));
        }
        String str = (String) this.b;
        int iIntValue = ((Integer) this.c).intValue();
        C6929pl c6929pl = new C6929pl(iIntValue, this.a, str, ((Integer) this.d).intValue(), ((Integer) this.e).intValue(), ((Integer) this.f).intValue());
        if (Objects.equals(str, "audio/mp4a-latm") && iIntValue == -1) {
            throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
        }
        return c6929pl;
    }

    public void k(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListH;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = JN1.t;
        C2231Vl1 c2231Vl1R = C2231Vl1.r(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
        View view2 = (View) this.b;
        EL2.c(view2, view2.getContext(), iArr, attributeSet, (TypedArray) c2231Vl1R.Q, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                C5829lf c5829lf = (C5829lf) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (c5829lf) {
                    colorStateListH = c5829lf.a.h(context2, i2);
                }
                if (colorStateListH != null) {
                    n(colorStateListH);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC8694wL2.q(view, c2231Vl1R.j(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC8694wL2.r(view, AbstractC4596h30.b(typedArray.getInt(2, -1), null));
            }
            c2231Vl1R.v();
        } catch (Throwable th) {
            c2231Vl1R.v();
            throw th;
        }
    }

    public C0907Is0 l(long j) {
        if (this.a == 4) {
            this.a = 5;
            return new C0907Is0(this, j);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    public void m(int i) {
        ColorStateList colorStateListH;
        this.a = i;
        C5829lf c5829lf = (C5829lf) this.c;
        if (c5829lf != null) {
            Context context = ((View) this.b).getContext();
            synchronized (c5829lf) {
                colorStateListH = c5829lf.a.h(context, i);
            }
        } else {
            colorStateListH = null;
        }
        n(colorStateListH);
        i();
    }

    public void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((XQ) this.d) == null) {
                this.d = new XQ();
            }
            XQ xq = (XQ) this.d;
            xq.c = colorStateList;
            xq.b = true;
        } else {
            this.d = null;
        }
        i();
    }

    public void o(ColorStateList colorStateList) {
        if (((XQ) this.e) == null) {
            this.e = new XQ();
        }
        XQ xq = (XQ) this.e;
        xq.c = colorStateList;
        xq.b = true;
        i();
    }

    public void p(PorterDuff.Mode mode) {
        if (((XQ) this.e) == null) {
            this.e = new XQ();
        }
        XQ xq = (XQ) this.e;
        xq.d = mode;
        xq.a = true;
        i();
    }

    public void q(C2558Yp0 c2558Yp0, String str) {
        if (this.a != 0) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        InterfaceC2365Wt interfaceC2365Wt = (InterfaceC2365Wt) this.e;
        interfaceC2365Wt.j0(str).j0("\r\n");
        int size = c2558Yp0.size();
        for (int i = 0; i < size; i++) {
            interfaceC2365Wt.j0(c2558Yp0.e(i)).j0(": ").j0(c2558Yp0.h(i)).j0("\r\n");
        }
        interfaceC2365Wt.j0("\r\n");
        this.a = 1;
    }

    public C5561kf(C4273fq1 c4273fq1, C5490kO1 c5490kO1, InterfaceC2469Xt interfaceC2469Xt, InterfaceC2365Wt interfaceC2365Wt) {
        this.b = c4273fq1;
        this.c = c5490kO1;
        this.d = interfaceC2469Xt;
        this.e = interfaceC2365Wt;
        this.f = new C1704Qj2(interfaceC2469Xt);
    }
}
