package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class JK extends View {
    public InterfaceC0035Ai0 O;
    public InterfaceC0035Ai0 P;
    public InterfaceC0035Ai0 Q;
    public boolean R;
    public String S;
    public final String T;
    public final String U;
    public final String V;
    public final float W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final Paint e0;
    public LinearGradient f0;
    public float g0;
    public List h0;
    public long i0;
    public boolean j0;
    public double k0;
    public long l0;
    public final RectF m0;
    public final RectF n0;
    public final C8864x o0;
    public final ML1 p0;

    public JK(Context context) {
        super(context);
        this.S = AbstractC8765wc3.h(context, R.string.shell_overlay_coding_title, new Object[0]);
        this.T = AbstractC8765wc3.h(context, R.string.shell_overlay_minimize, new Object[0]);
        this.U = AbstractC8765wc3.h(context, R.string.shell_overlay_stop, new Object[0]);
        this.V = AbstractC8765wc3.h(context, R.string.shell_overlay_coding_pill, new Object[0]);
        float f = getResources().getDisplayMetrics().density;
        this.W = f;
        Typeface typeface = Typeface.MONOSPACE;
        Paint paint = new Paint(1);
        paint.setTypeface(typeface);
        float f2 = 12.5f * f;
        paint.setTextSize(f2);
        this.a0 = paint;
        Paint paint2 = new Paint(1);
        paint2.setTypeface(Typeface.create("sans-serif-light", 0));
        paint2.setTextSize(14.5f * f);
        paint2.setColor(-1);
        this.b0 = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint3.setTextSize(f2);
        paint3.setColor(-1);
        this.c0 = paint3;
        this.d0 = new Paint(1);
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        this.e0 = paint4;
        this.g0 = -1.0f;
        this.h0 = Q50.O;
        this.i0 = -1L;
        this.m0 = new RectF();
        this.n0 = new RectF();
        this.o0 = new C8864x(this, 15);
        this.p0 = new ML1(this, 2);
    }

    private final float getLineHeight() {
        return this.a0.getFontSpacing();
    }

    public final void a(Canvas canvas, RectF rectF, String str, int i, int i2, int i3, boolean z) {
        float fHeight = rectF.height() / 2.0f;
        Paint paint = this.d0;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, fHeight, fHeight, paint);
        if (i3 != 0) {
            Paint paint2 = this.e0;
            paint2.setColor(i3);
            paint2.setStrokeWidth(1.2f * this.W);
            canvas.drawRoundRect(rectF, fHeight, fHeight, paint2);
        }
        Paint paint3 = z ? this.b0 : this.c0;
        paint3.setColor(i2);
        canvas.drawText(str, rectF.centerX() - (paint3.measureText(str) / 2.0f), (paint3.getTextSize() * 0.35f) + rectF.centerY(), paint3);
        paint3.setColor(-1);
    }

    public final boolean getCollapsed() {
        return this.R;
    }

    public final InterfaceC0035Ai0 getOnExpand() {
        return this.Q;
    }

    public final InterfaceC0035Ai0 getOnMinimize() {
        return this.P;
    }

    public final InterfaceC0035Ai0 getOnStop() {
        return this.O;
    }

    public final String getTitle() {
        return this.S;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8951xJ c8951xJ = C8951xJ.a;
        C8951xJ.i.add(this.o0);
        if (this.j0) {
            return;
        }
        this.j0 = true;
        Choreographer.getInstance().postFrameCallback(this.p0);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        C8951xJ c8951xJ = C8951xJ.a;
        C8951xJ.i.remove(this.o0);
        Choreographer.getInstance().removeFrameCallback(this.p0);
        this.j0 = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List listQ0;
        C8683wJ c8683wJ;
        long length;
        float f;
        float f2;
        int i;
        Canvas canvas2 = canvas;
        if (this.R) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
            float width = getWidth();
            float height = getHeight();
            float f3 = height / 2.0f;
            Paint paint = this.d0;
            paint.setColor(-233952172);
            canvas.drawRoundRect(0.0f, 0.0f, width, height, f3, f3, paint);
            Paint paint2 = this.e0;
            paint2.setColor(-13388289);
            float f4 = this.W;
            paint2.setStrokeWidth(1.2f * f4);
            float f5 = 0.6f * f4;
            canvas.drawRoundRect(f5, f5, width - f5, height - f5, f3, f3, paint2);
            paint.setColor(-13388289);
            canvas2.drawCircle(16.0f * f4, f3, 5.0f * f4, paint);
            Paint paint3 = this.c0;
            paint3.setColor(-3152897);
            canvas2.drawText(this.V, 30.0f * f4, (paint3.getTextSize() * 0.35f) + f3, paint3);
            return;
        }
        float width2 = getWidth();
        float height2 = getHeight();
        if (this.g0 != height2) {
            this.f0 = new LinearGradient(0.0f, 0.0f, 0.0f, height2, new int[]{-233952172, -234416338, -234682609}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP);
            this.g0 = height2;
        }
        this.d0.setShader(this.f0);
        canvas.drawRect(0.0f, 0.0f, width2, height2, this.d0);
        this.d0.setShader(null);
        float f6 = this.W;
        float f7 = 52.0f * f6;
        float f8 = height2 - (64.0f * f6);
        this.d0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f7, 858237183, 0, Shader.TileMode.CLAMP));
        float f9 = 16.0f * f6;
        canvas.drawRect(0.0f, 0.0f, width2, f7, this.d0);
        this.d0.setShader(null);
        float fSin = (((float) Math.sin(System.nanoTime() / 3.2E8d)) * 0.5f) + 0.5f;
        this.d0.setColor(-13388289);
        this.d0.setAlpha(AbstractC9316yf3.i((int) ((115 * fSin) + 140), 0, 255));
        float f10 = this.W;
        float f11 = f7;
        canvas2.drawCircle((4.0f * f10) + f9, f11 * 0.5f, 4.5f * f10, this.d0);
        this.d0.setAlpha(255);
        this.b0.setColor(-3152897);
        canvas2.drawText(AbstractC5868ln2.p0(38, this.S), (this.W * 16.0f) + f9, f11 * 0.62f, this.b0);
        this.e0.setColor(1428662527);
        this.e0.setStrokeWidth(this.W * 1.0f);
        canvas.drawLine(0.0f, f11, width2, f11, this.e0);
        RectF rectF = this.n0;
        float f12 = this.W;
        rectF.set(width2 - (112.0f * f12), 9.0f * f12, width2 - (16.0f * f12), 43.0f * f12);
        a(canvas, this.n0, this.T, 573024511, -13388289, -13388289, false);
        canvas.save();
        canvas2.clipRect(0.0f, f11, width2, f8);
        float f13 = width2 - (f9 * 2);
        C8951xJ c8951xJ = C8951xJ.a;
        if (C8951xJ.j == this.i0 && (!this.h0.isEmpty())) {
            f11 = f11;
        } else {
            this.i0 = C8951xJ.j;
            ArrayList arrayList = new ArrayList();
            synchronized (c8951xJ) {
                listQ0 = AbstractC6552oM.q0(C8951xJ.b);
            }
            synchronized (c8951xJ) {
                try {
                    EnumC8415vJ enumC8415vJ = C8951xJ.d;
                    if (enumC8415vJ != null) {
                        StringBuilder sb = C8951xJ.e;
                        if (sb.length() != 0) {
                            String string = sb.toString();
                            EnumC8415vJ enumC8415vJ2 = EnumC8415vJ.P;
                            if (enumC8415vJ == enumC8415vJ2) {
                                enumC8415vJ = (C8951xJ.g || C8951xJ.h) ? EnumC8415vJ.Q : enumC8415vJ2;
                            }
                            c8683wJ = new C8683wJ(C8951xJ.c, enumC8415vJ, string);
                        }
                    }
                    c8683wJ = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (C8683wJ c8683wJ2 : AbstractC6552oM.m0(200, AbstractC6552oM.c0(AbstractC6820pM.j(c8683wJ), listQ0))) {
                String str = c8683wJ2.c;
                EnumC8415vJ enumC8415vJ3 = c8683wJ2.b;
                if (str.length() == 0) {
                    arrayList.add(new IK(enumC8415vJ3, ""));
                } else {
                    int i2 = 0;
                    while (i2 < str.length()) {
                        int iBreakText = this.a0.breakText(str, i2, str.length(), true, f13, null) + i2;
                        int length2 = str.length();
                        if (iBreakText > length2) {
                            iBreakText = length2;
                        }
                        int i3 = i2 + 1;
                        if (iBreakText >= i3) {
                            i3 = iBreakText;
                        }
                        arrayList.add(new IK(enumC8415vJ3, str.substring(i2, i3)));
                        i2 = i3;
                    }
                }
            }
            this.h0 = arrayList;
        }
        synchronized (C8951xJ.a) {
            length = C8951xJ.f + ((long) C8951xJ.e.length());
        }
        double d = length;
        long jNanoTime = System.nanoTime();
        long j = this.l0;
        double dG = j == 0 ? 0.016d : AbstractC9316yf3.g((jNanoTime - j) / 1.0E9d, 0.0d, 0.05d);
        this.l0 = jNanoTime;
        double dG2 = (AbstractC9316yf3.g(AbstractC9316yf3.a(d - this.k0, 0.0d), 240.0d, 1800.0d) * dG) + this.k0;
        if (dG2 > d) {
            dG2 = d;
        }
        this.k0 = dG2;
        boolean z = dG2 < d - 0.5d;
        Iterator it = this.h0.iterator();
        int length3 = 0;
        while (it.hasNext()) {
            length3 += ((IK) it.next()).a.length() + 1;
        }
        double d2 = this.k0 - d;
        double d3 = length3;
        double dG3 = AbstractC9316yf3.g(d2 + d3, 0.0d, d3);
        int size = this.h0.size();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = -1;
        while (true) {
            if (i4 >= size) {
                f = f9;
                break;
            }
            int length4 = ((IK) this.h0.get(i4)).a.length() + 1;
            f = f9;
            double d4 = i5;
            if (d4 >= dG3) {
                break;
            }
            i6 = AbstractC9316yf3.i((int) (dG3 - d4), 0, ((IK) this.h0.get(i4)).a.length());
            i5 += length4;
            i7 = i4;
            i4++;
            f9 = f;
        }
        int i8 = i7 + 1;
        float f14 = 6.0f;
        float lineHeight = (f8 - (this.W * 6.0f)) - (i7 * getLineHeight());
        int i9 = 0;
        while (i9 < i8) {
            IK ik = (IK) this.h0.get(i9);
            String strSubstring = (i9 != i7 || i6 >= ik.a.length()) ? ik.a : ik.a.substring(0, i6);
            if (lineHeight <= f11 - getLineHeight() || lineHeight >= getLineHeight() + f8 || strSubstring.length() <= 0) {
                f2 = f;
            } else {
                Paint paint4 = this.a0;
                switch (ik.b.ordinal()) {
                    case 0:
                        i = -7696488;
                        break;
                    case 1:
                        i = -4590140;
                        break;
                    case 2:
                        i = -8585348;
                        break;
                    case 3:
                        i = -10497025;
                        break;
                    case 4:
                        i = -12976364;
                        break;
                    case 5:
                        i = -45747;
                        break;
                    case 6:
                        i = -1;
                        break;
                    case 7:
                        i = -15795;
                        break;
                    default:
                        throw new C6288nN();
                }
                paint4.setColor(i);
                float f15 = f;
                canvas2.drawText(strSubstring, f15, lineHeight, this.a0);
                if (i9 == i7 && z && (jNanoTime / 400000000) % 2 == 0) {
                    float fMeasureText = this.a0.measureText(strSubstring) + f15;
                    this.a0.setColor(-12976364);
                    float f16 = (this.W * 1.0f) + fMeasureText;
                    float textSize = lineHeight - (this.a0.getTextSize() * 0.8f);
                    float f17 = this.W;
                    f2 = f15;
                    i9 = i9;
                    lineHeight = lineHeight;
                    i6 = i6;
                    canvas.drawRect(f16, textSize, (f14 * f17) + fMeasureText, (f17 * 2.0f) + lineHeight, this.a0);
                } else {
                    f2 = f15;
                }
                lineHeight += getLineHeight();
                i9++;
                i6 = i6;
                f = f2;
                f14 = 6.0f;
                canvas2 = canvas;
            }
            lineHeight += getLineHeight();
            i9++;
            i6 = i6;
            f = f2;
            f14 = 6.0f;
            canvas2 = canvas;
        }
        float f18 = f;
        canvas.restore();
        if (z && !this.j0) {
            this.j0 = true;
            Choreographer.getInstance().postFrameCallback(this.p0);
        }
        float f19 = f11 + (46.0f * this.W);
        this.d0.setShader(new LinearGradient(0.0f, f11, 0.0f, f19, -234416338, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f11, width2, f19, this.d0);
        this.d0.setShader(null);
        RectF rectF2 = this.m0;
        float f20 = this.W;
        rectF2.set(f18, (12.0f * f20) + f8, width2 - f18, height2 - (16.0f * f20));
        a(canvas, this.m0, this.U, 872364878, -38022, 1728002894, true);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        if (motionEvent.getAction() != 1) {
            return true;
        }
        if (this.R) {
            InterfaceC0035Ai0 interfaceC0035Ai1 = this.Q;
            if (interfaceC0035Ai1 != null) {
                interfaceC0035Ai1.a();
            }
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.m0.contains(x, y)) {
            InterfaceC0035Ai0 interfaceC0035Ai2 = this.O;
            if (interfaceC0035Ai2 != null) {
                interfaceC0035Ai2.a();
            }
        } else if (this.n0.contains(x, y) && (interfaceC0035Ai0 = this.P) != null) {
            interfaceC0035Ai0.a();
        }
        return true;
    }

    public final void setCollapsed(boolean z) {
        if (this.R == z) {
            return;
        }
        this.R = z;
        requestLayout();
        invalidate();
    }

    public final void setOnExpand(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.Q = interfaceC0035Ai0;
    }

    public final void setOnMinimize(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.P = interfaceC0035Ai0;
    }

    public final void setOnStop(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = interfaceC0035Ai0;
    }

    public final void setTitle(String str) {
        this.S = str;
    }
}
