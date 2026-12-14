package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GN1 {
    public static final GN1 a = new GN1();
    public static final List b = AbstractC6820pM.i(new C5911ly1(-14996918, -11567873), new C5911ly1(-13952182, -7643914), new C5911ly1(-11920598, -38037), new C5911ly1(-15716053, -13773633), new C5911ly1(-12966896, -680437), new C5911ly1(-15460836, -11840157));

    public static Bitmap a(GN1 gn1, Context context, Bitmap bitmap, String str, String str2, String str3, FN1 fn1, C2296Wb2 c2296Wb2, float f, int i) {
        FN1 fn2;
        int i2;
        Object nu1;
        Object nu2;
        Typeface typeface;
        Typeface typeface2;
        Float fValueOf;
        String str4 = str;
        String str5 = (i & 8) != 0 ? "" : str2;
        float f2 = (i & 128) != 0 ? 0.1f : f;
        gn1.getClass();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i3 = c2296Wb2.c;
        int i4 = c2296Wb2.d;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        FN1 fn3 = bitmap == null ? FN1.GRADIENT : fn1;
        if (fn3 == FN1.GRADIENT) {
            int iHashCode = str.hashCode();
            List list = b;
            C5911ly1 c5911ly1 = (C5911ly1) list.get(Math.floorMod(iHashCode, list.size()));
            int iIntValue = ((Number) c5911ly1.O).intValue();
            int iIntValue2 = ((Number) c5911ly1.P).intValue();
            Paint paint = new Paint(1);
            float f3 = i3;
            float f4 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, f3, f4, iIntValue, iIntValue2, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, f3, f4, paint);
            fn2 = fn3;
            i2 = 1;
        } else {
            FN1 fn4 = fn3;
            canvas.drawBitmap(AbstractC3157bf3.c(bitmap, c2296Wb2), 0.0f, 0.0f, (Paint) null);
            float f5 = i3;
            float f6 = i4;
            FN1 fn5 = FN1.LIGHT;
            int i5 = fn4 == fn5 ? -1 : -16777216;
            float f7 = fn4 == fn5 ? 0.55f : 0.44f;
            Paint paint2 = new Paint();
            paint2.setColor(i5);
            paint2.setAlpha((int) (255 * f7));
            int i6 = i5;
            fn2 = fn4;
            canvas.drawRect(0.0f, 0.0f, f5, f6, paint2);
            float f8 = f6 * 0.45f;
            Paint paint3 = new Paint(1);
            paint3.setShader(new LinearGradient(0.0f, f8, 0.0f, f6, b(i6, 0), b(i6, 127), Shader.TileMode.CLAMP));
            i2 = 1;
            canvas.drawRect(0.0f, f8, f5, f6, paint3);
        }
        int i7 = fn2 == FN1.LIGHT ? -15460836 : -1;
        float f9 = i3;
        float f10 = i4;
        float f11 = f2 * f9;
        float f12 = f9 - (2 * f11);
        try {
            nu1 = AbstractC8461vU1.a(context, R.font.inter_bold);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = nu1;
        if (obj instanceof NU1) {
            obj = null;
        }
        Typeface typeface3 = (Typeface) obj;
        if (typeface3 == null) {
            typeface3 = Typeface.DEFAULT_BOLD;
        }
        try {
            nu2 = AbstractC8461vU1.a(context, R.font.inter_medium);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        Typeface typeface4 = (Typeface) nu2;
        if (typeface4 == null) {
            typeface4 = Typeface.DEFAULT_BOLD;
        }
        Paint paint4 = new Paint(i2);
        paint4.setColor(i7);
        paint4.setTypeface(typeface3);
        paint4.setShadowLayer(0.012f * f9, 0.0f, 0.004f * f9, b(-16777216, 120));
        float f13 = 0.58f * f10;
        float f14 = 0.038f * f9;
        float f15 = 0.115f * f9;
        K k = new K(paint4, 28);
        DN1 dn1 = new DN1(f14, AbstractC8780wf3.e(str4, f12, new EN1(k, f14, 1)));
        float f16 = f14;
        int i8 = 0;
        while (i8 < 7) {
            float f17 = (f16 + f15) / 2.0f;
            float f18 = f16;
            float f19 = f15;
            List listE = AbstractC8780wf3.e(str4, f12, new EN1(k, f17, 0));
            float size = listE.size() * f17 * 1.3f;
            Iterator it = listE.iterator();
            if (it.hasNext()) {
                float fFloatValue = ((Number) k.j((String) it.next(), Float.valueOf(f17))).floatValue();
                while (it.hasNext()) {
                    fFloatValue = Math.max(fFloatValue, ((Number) k.j((String) it.next(), Float.valueOf(f17))).floatValue());
                    typeface4 = typeface4;
                }
                typeface2 = typeface4;
                fValueOf = Float.valueOf(fFloatValue);
            } else {
                typeface2 = typeface4;
                fValueOf = null;
            }
            float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.0f;
            if (size > f13 || fFloatValue2 > f12) {
                f16 = f18;
                f15 = f17;
            } else {
                f15 = f19;
                dn1 = new DN1(f17, listE);
                f16 = f17;
            }
            i8++;
            f11 = f11;
            str4 = str;
            typeface4 = typeface2;
        }
        Typeface typeface5 = typeface4;
        float f20 = f11;
        float f21 = dn1.a;
        paint4.setTextSize(f21);
        float f22 = 1.3f * f21;
        List<String> list2 = dn1.b;
        float size2 = ((0.85f * f21) + ((f10 - (list2.size() * f22)) / 2.0f)) - (f10 * 0.03f);
        for (String str6 : list2) {
            canvas.drawText(str6, (f9 - paint4.measureText(str6)) / 2.0f, size2, paint4);
            size2 += f22;
        }
        if (!AbstractC8011tn2.o(str5)) {
            Paint paint5 = new Paint(1);
            paint5.setColor(b(i7, 215));
            typeface = typeface5;
            paint5.setTypeface(typeface);
            paint5.setTextSize(f21 * 0.42f);
            paint5.setShadowLayer(0.008f * f9, 0.0f, 0.003f * f9, b(-16777216, 100));
            String strH = AbstractC1329Mu.h("— ", AbstractC5868ln2.s0(AbstractC5868ln2.X("—", AbstractC5868ln2.s0(str5).toString())).toString());
            canvas.drawText(strH, (f9 - paint5.measureText(strH)) / 2.0f, (f22 * 0.5f) + size2, paint5);
        } else {
            typeface = typeface5;
        }
        if (!AbstractC8011tn2.o(str3)) {
            Paint paint6 = new Paint(1);
            paint6.setColor(b(i7, 165));
            paint6.setTypeface(typeface);
            paint6.setTextSize(0.03f * f9);
            String string = AbstractC5868ln2.s0(str3).toString();
            canvas.drawText(string, (f9 - paint6.measureText(string)) / 2.0f, f10 - (f20 * 0.55f), paint6);
        }
        return bitmapCreateBitmap;
    }

    public static int b(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }
}
