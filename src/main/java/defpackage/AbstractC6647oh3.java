package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import androidx.compose.ui.draw.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: oh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6647oh3 {
    public static final void a(JN jn, C7639sQ c7639sQ, int i) {
        int i2;
        int i3 = 16;
        c7639sQ.d0(674185128);
        int i4 = 6;
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(jn) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            GM1 gm1 = NX1.a;
            LX1 lx1 = (LX1) c7639sQ.l(gm1);
            Object[] objArr = {lx1};
            C7884tK0 c7884tK0 = C7884tK0.R;
            AK0 ak0 = new AK0(lx1, 1);
            YJ1 yj1 = AbstractC3389cY1.a;
            YJ1 yj2 = new YJ1(i3, c7884tK0, ak0);
            boolean zI = c7639sQ.i(lx1);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                objQ = new QA0(lx1, i4);
                c7639sQ.l0(objQ);
            }
            Object obj = (BK0) AbstractC6374ng3.d(objArr, yj2, (InterfaceC0035Ai0) objQ, c7639sQ, 0, 4);
            AbstractC4242fi3.a(gm1.a(obj), ZF2.m(1863926504, c7639sQ, new S8(i3, obj, jn)), c7639sQ, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new CK0(jn, i, 0);
        }
    }

    public static final C3056bI b(float f, float f2, float f3, long j) {
        return new C3056bI(f, f2, f3, j, true);
    }

    public static final C3056bI c(float f, float f2, float f3, long j) {
        return new C3056bI(f, f2, f3, j, false);
    }

    public static final void d(InterfaceC2990b30 interfaceC2990b30, YJ1 yj1) {
        for (OH oh : (List) yj1.Q) {
            InterfaceC2990b30.j(interfaceC2990b30, ((C8675wH) yj1.P).a, Kf3.a(oh.a, oh.b), Mf3.a(oh.c, oh.d), Kf3.a(oh.e, oh.f), Mf3.a(oh.g, oh.h), 0.0f, null, 1, 480);
        }
    }

    public static final long e(int i, int i2, int i3, float f) {
        return Qh3.c(i, i2, i3, (int) ((f * 255.0f) + 0.5f));
    }

    public static InterfaceC3170bi1 f(InterfaceC3170bi1 interfaceC3170bi1, KH kh, float f) {
        return a.b(interfaceC3170bi1, new MH(kh, f, false));
    }

    public static final boolean g() {
        C4506gi.a.a();
        return C4506gi.d() == EnumC7423rc1.V;
    }

    public static final boolean h() {
        C4506gi.a.a();
        return C4506gi.c().t;
    }

    public static final YJ1 i(C2369Wu c2369Wu, KH kh, boolean z, C2788aI c2788aI, float f, int i, int i2, boolean z2) {
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        List list = c2788aI.c;
        for (Object obj : list) {
            if (((C3056bI) obj).e == z2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || i <= 0 || i2 <= 0) {
            return null;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fJ = j(((C3056bI) it.next()).c, c2369Wu.a());
        while (it.hasNext()) {
            fJ = Math.max(fJ, j(((C3056bI) it.next()).c, c2369Wu.a()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        C3056bI c3056bI = (C3056bI) it2.next();
        float fA = c2369Wu.a() * (Math.abs(c3056bI.b) + Math.abs(c3056bI.a));
        while (it2.hasNext()) {
            C3056bI c3056bI2 = (C3056bI) it2.next();
            fA = Math.max(fA, c2369Wu.a() * (Math.abs(c3056bI2.b) + Math.abs(c3056bI2.a)));
        }
        int iCeil = (int) Math.ceil((fJ * 3.0f) + f + fA);
        int i5 = iCeil + 2;
        if (i5 % 2 != 0) {
            i5 = iCeil + 3;
        }
        int i6 = (i5 * 2) + 4;
        int iMin = Math.min(i, i6);
        int iMin2 = Math.min(i2, i6);
        C8943xH c8943xH = AbstractC9211yH.a;
        int iL = AbstractC7404rY0.l(f);
        float fA2 = c2369Wu.a();
        String str = kh + "|" + z + "|" + iL + "|" + iMin + "|" + iMin2 + "|" + z2 + "|" + ((int) (100 * fA2));
        C8943xH c8943xH2 = AbstractC9211yH.a;
        C8675wH c8675wH = (C8675wH) c8943xH2.get(str);
        if (c8675wH != null) {
            i3 = i5;
            i4 = iMin;
        } else {
            SystemClock.elapsedRealtime();
            float f2 = iL;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((C3056bI) obj2).e == z2) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float fJ2 = j(((C3056bI) it3.next()).c, fA2);
            while (it3.hasNext()) {
                fJ2 = Math.max(fJ2, j(((C3056bI) it3.next()).c, fA2));
            }
            Iterator it4 = arrayList2.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            C3056bI c3056bI3 = (C3056bI) it4.next();
            float fAbs = (Math.abs(c3056bI3.b) + Math.abs(c3056bI3.a)) * fA2;
            while (it4.hasNext()) {
                C3056bI c3056bI4 = (C3056bI) it4.next();
                fAbs = Math.max(fAbs, (Math.abs(c3056bI4.b) + Math.abs(c3056bI4.a)) * fA2);
            }
            int i7 = 0;
            if (!z2 && (fJ2 > 0.0f || fAbs > 0.0f)) {
                int iCeil2 = (int) Math.ceil((fJ2 * 3.0f) + fAbs);
                int i8 = iCeil2 + 2;
                i7 = i8 % 2 == 0 ? i8 : iCeil2 + 3;
            }
            float f3 = z2 ? 1.0f : 0.5f;
            int i9 = i7 * 2;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(AbstractC7404rY0.l((i9 + iMin) * f3), AbstractC7404rY0.l((i9 + iMin2) * f3), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.scale(f3, f3);
            float f4 = i7;
            canvas.translate(f4, f4);
            float f5 = iMin;
            float f6 = iMin2;
            float fMin = Math.min(f2, Math.min(f5, f6) / 2.0f);
            Path.Direction direction = Path.Direction.CW;
            if (z2) {
                Path path = new Path();
                path.addRoundRect(0.0f, 0.0f, f5, f6, fMin, fMin, direction);
                canvas.clipPath(path);
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                C3056bI c3056bI5 = (C3056bI) it5.next();
                Iterator it6 = it5;
                float f7 = c3056bI5.a * fA2;
                float f8 = c3056bI5.b * fA2;
                int i10 = i5;
                float f9 = fA2;
                float fMax = Math.max(0.0f, (j(c3056bI5.c, fA2) - 0.5f) / 0.57735f);
                int i11 = iMin;
                Paint paint = new Paint(1);
                String str2 = str;
                C8943xH c8943xH3 = c8943xH2;
                paint.setColor(Qh3.n(c3056bI5.d));
                if (fMax > 0.0f) {
                    paint.setMaskFilter(new BlurMaskFilter(fMax, BlurMaskFilter.Blur.NORMAL));
                }
                Path path2 = new Path();
                if (c3056bI5.e) {
                    float fAbs2 = Math.abs(f8) + Math.abs(f7) + (fMax * 3.0f) + 4.0f;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                    float f10 = -fAbs2;
                    path2.addRect(f10, f10, f5 + fAbs2, f6 + fAbs2, direction);
                    path2.addRoundRect(f7, f8, f5 + f7, f6 + f8, fMin, fMin, direction);
                } else {
                    path2.addRoundRect(f7, f8, f5 + f7, f6 + f8, fMin, fMin, direction);
                }
                canvas.drawPath(path2, paint);
                str = str2;
                it5 = it6;
                fA2 = f9;
                c8943xH2 = c8943xH3;
                i5 = i10;
                iMin = i11;
            }
            i3 = i5;
            i4 = iMin;
            C8943xH c8943xH4 = c8943xH2;
            c8675wH = new C8675wH(new C6613ob(bitmapCreateBitmap), i7, f3);
            c8943xH4.put(str, c8675wH);
            bitmapCreateBitmap.getWidth();
            bitmapCreateBitmap.getHeight();
            SystemClock.elapsedRealtime();
            c8943xH4.size();
        }
        int i12 = c8675wH.b;
        float f11 = c8675wH.c;
        int i13 = i3;
        List<PH> listD = AbstractC6915ph3.d(i, i4, i13, i12, f11);
        List<PH> listD2 = AbstractC6915ph3.d(i2, iMin2, i13, i12, f11);
        ArrayList arrayList3 = new ArrayList(listD2.size() * listD.size());
        for (PH ph : listD2) {
            for (PH ph2 : listD) {
                int i14 = ph2.a;
                int i15 = ph.a;
                int i16 = ph2.b - i14;
                int i17 = ph.b - i15;
                int i18 = ph2.d;
                int i19 = ph2.c;
                int i20 = i18 - i19;
                int i21 = ph.d;
                int i22 = ph.c;
                arrayList3.add(new OH(i14, i15, i16, i17, i19, i22, i20, i21 - i22));
            }
        }
        return new YJ1(5, c8675wH, arrayList3);
    }

    public static final float j(float f, float f2) {
        return (f * f2) / 2.0f;
    }

    public static String k(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strF;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strF = "null";
            } else {
                try {
                    strF = obj.toString();
                } catch (Exception e) {
                    String strG = NK.g(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strG), (Throwable) e);
                    strF = AbstractC6079mb1.f("<", strG, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strF;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
