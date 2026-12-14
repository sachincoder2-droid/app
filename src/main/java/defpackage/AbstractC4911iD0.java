package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.provider.Settings;
import android.text.TextPaint;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: iD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4911iD0 {
    public static final YJ1 a;

    static {
        MP mp = MP.r0;
        C0283Cs0 c0283Cs0 = C0283Cs0.e0;
        YJ1 yj1 = AbstractC3389cY1.a;
        a = new YJ1(16, mp, c0283Cs0);
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0ced  */
    /* JADX WARN: Code duplicated, block: B:187:0x0cf4  */
    /* JADX WARN: Code duplicated, block: B:189:0x0cfa  */
    /* JADX WARN: Code duplicated, block: B:194:0x0d18  */
    /* JADX WARN: Code duplicated, block: B:197:0x0dd1  */
    /* JADX WARN: Code duplicated, block: B:199:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:201:0x0de0  */
    /* JADX WARN: Code duplicated, block: B:206:0x0dfe  */
    /* JADX WARN: Code duplicated, block: B:211:0x0e1d  */
    /* JADX WARN: Code duplicated, block: B:217:0x0ea8  */
    /* JADX WARN: Code duplicated, block: B:219:0x0eac  */
    public static final void a(boolean z, boolean z2, C1396Nk2 c1396Nk2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, int i, C7639sQ c7639sQ, int i2, int i3) {
        int i4;
        int i5;
        boolean z3;
        Context context;
        float f;
        MP mp;
        MP mp2;
        b bVar;
        int i6;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        MP mp3;
        float f2;
        MM mmA;
        int i8;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(-855643282);
        if ((i2 & 14) == 0) {
            i4 = i2 | (c7639sQ.h(z) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= c7639sQ.h(z2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= c7639sQ.g(c1396Nk2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai1) ? 131072 : 65536;
        }
        int i9 = i4 | 1572864;
        int i10 = 128 & i3;
        if (i10 != 0) {
            i9 = i4 | 14155776;
            i5 = i;
        } else {
            i5 = i;
            if ((i2 & 29360128) == 0) {
                i9 |= c7639sQ.e(i5) ? 8388608 : 4194304;
            }
        }
        int i11 = i9;
        if ((i11 & 23967451) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            int i12 = i10 != 0 ? 0 : i5;
            Context context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            GY gy = (GY) c7639sQ.l(CQ.f);
            View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
            InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ.l(CQ.i);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            c7639sQ.b0(22681954);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                try {
                    z3 = Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
                } catch (Exception unused) {
                }
                objQ = Boolean.valueOf(z3);
                c7639sQ.l0(objQ);
            }
            boolean zBooleanValue = ((Boolean) objQ).booleanValue();
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C0683Go0.s0, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C0683Go0.r0, c7639sQ, 3080, 6);
            C7963td0 c7963td0 = (C7963td0) AbstractC6374ng3.d(new Object[0], a, C0683Go0.q0, c7639sQ, 3144, 4);
            c7639sQ.b0(22690126);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C7856tD0();
                c7639sQ.l0(objQ2);
            }
            C7856tD0 c7856tD0 = (C7856tD0) objQ2;
            Object objI = AbstractC9355yo2.i(22691573, c7639sQ, false);
            if (objI == obj) {
                objI = new SC0();
                c7639sQ.l0(objI);
            }
            SC0 sc0 = (SC0) objI;
            Object objI2 = AbstractC9355yo2.i(22693134, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = new C7180qh0();
                c7639sQ.l0(objI2);
            }
            C7180qh0 c7180qh0 = (C7180qh0) objI2;
            Object objI3 = AbstractC9355yo2.i(22694456, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = S03.e(0L);
                c7639sQ.l0(objI3);
            }
            C8590vy1 c8590vy1 = (C8590vy1) objI3;
            Object objI4 = AbstractC9355yo2.i(22696343, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(22698134, c7639sQ, false);
            if (objI5 == obj) {
                objI5 = R03.d(0);
                c7639sQ.l0(objI5);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI5;
            Object objI6 = AbstractC9355yo2.i(22699883, c7639sQ, false);
            if (objI6 == obj) {
                Object obj2 = BG2.a;
                String str = BG2.c(context2).O;
                C8128uE0 c8128uE0 = EnumC8942xG2.P;
                objI6 = Integer.valueOf(AbstractC2894ag3.b(str, "en") ? R.raw.intro_film_en : R.raw.intro_film_hi);
                c7639sQ.l0(objI6);
            }
            int iIntValue = ((Number) objI6).intValue();
            c7639sQ.r(false);
            c7639sQ.b0(22704142);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                context = context2;
                objQ3 = new C6517oD0(context, iIntValue, new QA0(c7963td0, 2));
                c7639sQ.l0(objQ3);
            } else {
                context = context2;
            }
            C6517oD0 c6517oD0 = (C6517oD0) objQ3;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(Boolean.valueOf(z2), c7639sQ);
            String strI = AbstractC5952m63.i(R.string.shell_intro_touch, c7639sQ);
            String strI2 = AbstractC5952m63.i(R.string.shell_intro_line1, c7639sQ);
            Context context3 = context;
            String strI3 = AbstractC5952m63.i(R.string.shell_intro_line2, c7639sQ);
            String strI4 = AbstractC5952m63.i(R.string.shell_intro_line3, c7639sQ);
            String strI5 = AbstractC5952m63.i(R.string.shell_intro_line4, c7639sQ);
            String strI6 = AbstractC5952m63.i(R.string.shell_app_brand_maya, c7639sQ);
            Object objI7 = AbstractC6820pM.i(AbstractC5952m63.i(R.string.shell_intro_item_calls, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_whatsapp, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_youtube, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_alarms, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_phone, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_music, c7639sQ), AbstractC5952m63.i(R.string.shell_intro_item_reminders, c7639sQ));
            c7639sQ.b0(22734227);
            boolean zG = c7639sQ.g(strI) | c7639sQ.g(strI2) | c7639sQ.g(strI3) | c7639sQ.g(strI4) | c7639sQ.g(strI5) | c7639sQ.g(strI6) | c7639sQ.g(objI7);
            Object objQ4 = c7639sQ.Q();
            if (zG || objQ4 == obj) {
                sc0.b = new C5410k52(strI, AbstractC6820pM.i(strI2, strI3, strI4, strI5), strI6, objI7);
                sc0.c = true;
                objQ4 = Boolean.TRUE;
                c7639sQ.l0(objQ4);
            }
            ((Boolean) objQ4).getClass();
            c7639sQ.r(false);
            c7639sQ.b0(22740823);
            boolean zG2 = c7639sQ.g(interfaceC7175qg0);
            Object objQ5 = c7639sQ.Q();
            if (zG2 || objQ5 == obj) {
                objQ5 = g(interfaceC7175qg0, AbstractC7053qD0.k);
                c7639sQ.l0(objQ5);
            }
            Typeface typeface = (Typeface) objQ5;
            c7639sQ.r(false);
            c7639sQ.b0(22743604);
            boolean zG3 = c7639sQ.g(interfaceC7175qg0);
            Object objQ6 = c7639sQ.Q();
            if (zG3 || objQ6 == obj) {
                objQ6 = g(interfaceC7175qg0, AbstractC7053qD0.l);
                c7639sQ.l0(objQ6);
            }
            Typeface typeface2 = (Typeface) objQ6;
            c7639sQ.r(false);
            c7639sQ.b0(22746292);
            boolean zG4 = c7639sQ.g(interfaceC7175qg0);
            Object objQ7 = c7639sQ.Q();
            if (zG4 || objQ7 == obj) {
                objQ7 = g(interfaceC7175qg0, AbstractC7053qD0.m);
                c7639sQ.l0(objQ7);
            }
            Typeface typeface3 = (Typeface) objQ7;
            c7639sQ.r(false);
            c7639sQ.b0(22748535);
            boolean zG5 = c7639sQ.g(gy) | c7639sQ.g(typeface) | c7639sQ.g(typeface2) | c7639sQ.g(typeface3);
            Object objQ8 = c7639sQ.Q();
            if (zG5 || objQ8 == obj) {
                sc0.getClass();
                ZA2 za2 = AbstractC7053qD0.k;
                sc0.S = gy.l0(za2.a.b);
                TextPaint textPaint = sc0.K;
                textPaint.setTypeface(typeface);
                textPaint.setTextSize(sc0.S);
                textPaint.setLetterSpacing(SC0.i(za2));
                TextPaint textPaint2 = sc0.L;
                textPaint2.setTypeface(typeface);
                textPaint2.setTextSize(sc0.S);
                textPaint2.setLetterSpacing(SC0.i(za2));
                textPaint2.setStrokeWidth(gy.C(AbstractC6785pD0.d));
                C7518ry1 c7518ry1 = za2.b;
                sc0.T = Math.max(0.0f, (Xa3.n(c7518ry1.c) ^ true ? gy.l0(c7518ry1.c) : sc0.S * 1.3f) - textPaint.getFontSpacing());
                float fMax = Math.max(1.0f, textPaint.getFontSpacing() + sc0.T);
                int i13 = sc0.y;
                textPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, fMax, new int[]{i13, i13, sc0.z, sc0.t}, new float[]{0.0f, 0.12f, 0.6f, 1.0f}, Shader.TileMode.REPEAT));
                ZA2 za3 = AbstractC7053qD0.l;
                sc0.U = gy.l0(za3.a.b);
                TextPaint textPaint3 = sc0.M;
                textPaint3.setTypeface(typeface2);
                textPaint3.setLetterSpacing(SC0.i(za3));
                TextPaint textPaint4 = sc0.N;
                textPaint4.setTypeface(typeface2);
                textPaint4.setLetterSpacing(SC0.i(za3));
                ZA2 za4 = AbstractC7053qD0.m;
                sc0.V = gy.l0(za4.a.b);
                TextPaint textPaint5 = sc0.O;
                textPaint5.setTypeface(typeface3);
                textPaint5.setLetterSpacing(SC0.i(za4));
                sc0.Y = gy.a() * 8.0f;
                sc0.c = true;
                objQ8 = Boolean.TRUE;
                c7639sQ.l0(objQ8);
            }
            ((Boolean) objQ8).getClass();
            c7639sQ.r(false);
            C3334cK2 c3334cK2D = AbstractC3959ef3.d(AbstractC6726p03.j(), c7639sQ);
            C6986pz0 c6986pz0B = E93.a;
            if (c6986pz0B != null) {
                f = 6.0f;
            } else {
                C6450nz0 c6450nz0 = new C6450nz0("Rounded.Forum", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i14 = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1 = new C0724Gy1();
                f = 6.0f;
                c0724Gy1.i(20.0f, 6.0f);
                c0724Gy1.f(-1.0f);
                c0724Gy1.m(8.0f);
                c0724Gy1.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                c0724Gy1.g(6.0f, 15.0f);
                c0724Gy1.m(1.0f);
                c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                c0724Gy1.f(10.0f);
                c0724Gy1.h(4.0f, 4.0f);
                c0724Gy1.g(22.0f, 8.0f);
                c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                AbstractC7896tN0.k(c0724Gy1, 17.0f, 11.0f, 17.0f, 4.0f);
                c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                c0724Gy1.g(4.0f, 2.0f);
                c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                c0724Gy1.m(13.0f);
                c0724Gy1.h(4.0f, -4.0f);
                c0724Gy1.f(9.0f);
                c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c0724Gy1.b();
                C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                E93.a = c6986pz0B;
            }
            C3334cK2 c3334cK2D2 = AbstractC3959ef3.d(c6986pz0B, c7639sQ);
            C6986pz0 c6986pz0B2 = AbstractC6923pj1.b;
            if (c6986pz0B2 == null) {
                C6450nz0 c6450nz1 = new C6450nz0("Rounded.SmartDisplay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i15 = ZJ2.a;
                C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy2 = new C0724Gy1();
                c0724Gy2.i(20.0f, 4.0f);
                c0724Gy2.e(4.0f);
                c0724Gy2.c(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
                c0724Gy2.m(12.0f);
                c0724Gy2.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                c0724Gy2.f(16.0f);
                c0724Gy2.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c0724Gy2.l(f);
                c0724Gy2.c(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
                c0724Gy2.b();
                c0724Gy2.i(9.5f, 14.67f);
                c0724Gy2.l(9.33f);
                c0724Gy2.d(0.0f, -0.79f, 0.88f, -1.27f, 1.54f, -0.84f);
                c0724Gy2.h(4.15f, 2.67f);
                c0724Gy2.d(0.61f, 0.39f, 0.61f, 1.29f, 0.0f, 1.68f);
                c0724Gy2.h(-4.15f, 2.67f);
                c0724Gy2.c(10.38f, 15.94f, 9.5f, 15.46f, 9.5f, 14.67f);
                c0724Gy2.b();
                C6450nz0.a(c6450nz1, c0724Gy2.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B2 = c6450nz1.b();
                AbstractC6923pj1.b = c6986pz0B2;
            }
            C3334cK2 c3334cK2D3 = AbstractC3959ef3.d(c6986pz0B2, c7639sQ);
            C6986pz0 c6986pz0B3 = L93.a;
            if (c6986pz0B3 == null) {
                C6450nz0 c6450nz2 = new C6450nz0("Rounded.Alarm", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i16 = ZJ2.a;
                C0453Ei2 c0453Ei4 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1D = NK.d(15.87f, 15.25f, -3.37f, -2.0f);
                c0724Gy1D.g(12.5f, 8.72f);
                c0724Gy1D.d(0.0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f);
                c0724Gy1D.f(-0.06f);
                c0724Gy1D.d(-0.4f, 0.0f, -0.72f, 0.32f, -0.72f, 0.72f);
                c0724Gy1D.m(4.72f);
                c0724Gy1D.d(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
                c0724Gy1D.h(3.65f, 2.19f);
                c0724Gy1D.d(0.34f, 0.2f, 0.78f, 0.1f, 0.98f, -0.24f);
                c0724Gy1D.d(0.21f, -0.35f, 0.1f, -0.8f, -0.25f, -1.0f);
                AbstractC7896tN0.k(c0724Gy1D, 21.18f, 5.01f, 18.1f, 2.45f);
                c0724Gy1D.d(-0.42f, -0.35f, -1.05f, -0.3f, -1.41f, 0.13f);
                c0724Gy1D.d(-0.35f, 0.42f, -0.29f, 1.05f, 0.13f, 1.41f);
                c0724Gy1D.h(3.07f, 2.56f);
                c0724Gy1D.d(0.42f, 0.35f, 1.05f, 0.3f, 1.41f, -0.13f);
                c0724Gy1D.d(0.36f, -0.42f, 0.3f, -1.05f, -0.12f, -1.41f);
                c0724Gy1D.b();
                c0724Gy1D.i(4.1f, 6.55f);
                c0724Gy1D.h(3.07f, -2.56f);
                c0724Gy1D.d(0.43f, -0.36f, 0.49f, -0.99f, 0.13f, -1.41f);
                c0724Gy1D.d(-0.35f, -0.43f, -0.98f, -0.48f, -1.4f, -0.13f);
                c0724Gy1D.g(2.82f, 5.01f);
                c0724Gy1D.d(-0.42f, 0.36f, -0.48f, 0.99f, -0.12f, 1.41f);
                c0724Gy1D.d(0.35f, 0.43f, 0.98f, 0.48f, 1.4f, 0.13f);
                c0724Gy1D.b();
                c0724Gy1D.i(12.0f, 4.0f);
                c0724Gy1D.d(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                c0724Gy1D.k(4.03f, 9.0f, 9.0f, 9.0f);
                c0724Gy1D.k(9.0f, -4.03f, 9.0f, -9.0f);
                c0724Gy1D.k(-4.03f, -9.0f, -9.0f, -9.0f);
                c0724Gy1D.b();
                c0724Gy1D.i(12.0f, 20.0f);
                c0724Gy1D.d(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
                c0724Gy1D.k(3.14f, -7.0f, 7.0f, -7.0f);
                c0724Gy1D.k(7.0f, 3.14f, 7.0f, 7.0f);
                c0724Gy1D.k(-3.14f, 7.0f, -7.0f, 7.0f);
                c0724Gy1D.b();
                C6450nz0.a(c6450nz2, c0724Gy1D.O, "", c0453Ei4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B3 = c6450nz2.b();
                L93.a = c6986pz0B3;
            }
            C3334cK2 c3334cK2D4 = AbstractC3959ef3.d(c6986pz0B3, c7639sQ);
            C6986pz0 c6986pz0B4 = Bb3.a;
            if (c6986pz0B4 == null) {
                C6450nz0 c6450nz3 = new C6450nz0("Rounded.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i17 = ZJ2.a;
                C0453Ei2 c0453Ei5 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy3 = new C0724Gy1();
                c0724Gy3.i(8.79f, 9.24f);
                c0724Gy3.l(5.5f);
                c0724Gy3.d(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
                c0724Gy3.k(2.5f, 1.12f, 2.5f, 2.5f);
                c0724Gy3.m(3.74f);
                c0724Gy3.d(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
                c0724Gy3.d(0.0f, -2.49f, -2.01f, -4.5f, -4.5f, -4.5f);
                c0724Gy3.k(-4.5f, 2.01f, -4.5f, 4.5f);
                c0724Gy3.c(6.79f, 7.06f, 7.58f, 8.43f, 8.79f, 9.24f);
                c0724Gy3.b();
                c0724Gy3.i(14.29f, 11.71f);
                c0724Gy3.d(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f);
                c0724Gy3.f(-0.61f);
                c0724Gy3.m(-6.0f);
                c0724Gy3.d(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                c0724Gy3.k(-1.5f, 0.67f, -1.5f, 1.5f);
                c0724Gy3.m(10.74f);
                c0724Gy3.h(-3.44f, -0.72f);
                c0724Gy3.d(-0.37f, -0.08f, -0.76f, 0.04f, -1.03f, 0.31f);
                c0724Gy3.d(-0.43f, 0.44f, -0.43f, 1.14f, 0.0f, 1.58f);
                c0724Gy3.h(4.01f, 4.01f);
                c0724Gy3.c(9.71f, 21.79f, 10.22f, 22.0f, 10.75f, 22.0f);
                c0724Gy3.f(6.1f);
                c0724Gy3.d(1.0f, 0.0f, 1.84f, -0.73f, 1.98f, -1.72f);
                c0724Gy3.h(0.63f, -4.47f);
                c0724Gy3.d(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f);
                c0724Gy3.g(14.29f, 11.71f);
                c0724Gy3.b();
                C6450nz0.a(c6450nz3, c0724Gy3.O, "", c0453Ei5, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B4 = c6450nz3.b();
                Bb3.a = c6986pz0B4;
            }
            List listI = AbstractC6820pM.i(c3334cK2D, c3334cK2D2, c3334cK2D3, c3334cK2D4, AbstractC3959ef3.d(c6986pz0B4, c7639sQ), AbstractC3959ef3.d(AbstractC6726p03.Y(), c7639sQ), AbstractC3959ef3.d(AbstractC6726p03.j0(), c7639sQ));
            c7639sQ.b0(22765479);
            Object objQ9 = c7639sQ.Q();
            if (objQ9 == obj) {
                long j = AbstractC7053qD0.c;
                Object c0482Eq = new C0482Eq(j, 5, Build.VERSION.SDK_INT >= 29 ? C0586Fq.a.a(j, 5) : new PorterDuffColorFilter(Qh3.n(j), T93.d(5)));
                c7639sQ.l0(c0482Eq);
                objQ9 = c0482Eq;
            } else {
                strI3 = strI3;
            }
            C0482Eq c0482Eq2 = (C0482Eq) objQ9;
            Object objI8 = AbstractC9355yo2.i(22768465, c7639sQ, false);
            if (objI8 == obj) {
                objI8 = new boolean[1];
                c7639sQ.l0(objI8);
            }
            boolean[] zArr = (boolean[]) objI8;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C3304cD0(c6517oD0, z2, interfaceC6123mk1, null), Boolean.valueOf(z2));
            AbstractC7693sc3.a(false, new C2769aD0(zArr, z, c7963td0, c6517oD0, interfaceC0035Ai1, interfaceC6123mk1, 1), c7639sQ, 0, 1);
            A03.e(c7639sQ, new C3572dD0(interfaceC6123mk2, zArr, z, c7963td0, c6517oD0, interfaceC0035Ai1, interfaceC6123mk1, null), Boolean.valueOf(b(interfaceC6123mk2)));
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new C3839eD0(c6517oD0, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk1O, null), ug2);
            A03.a(interfaceC6289nN0, new A1(interfaceC6289nN0, c7180qh0, c6517oD0, 29), c7639sQ);
            A03.a(ug2, new C2650Zm0(c6517oD0, 10), c7639sQ);
            A03.a(view, new C2650Zm0(view, 11), c7639sQ);
            A03.e(c7639sQ, new VC0(c7180qh0, zBooleanValue, c7963td0, c6517oD0, c7856tD0, c1396Nk2, c8590vy1, interfaceC6123mk2, interfaceC6123mk1, interfaceC6123mk3, c8322uy1, null), ug2);
            boolean zC = c(interfaceC6123mk1);
            int iH = c8322uy1.h();
            if (iH == 1) {
                strI5 = strI2;
            } else if (iH == 2) {
                strI5 = strI3;
            } else if (iH == 3) {
                strI5 = strI4;
            } else if (iH != 4) {
                strI5 = "";
            }
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, new A1(c8590vy1, c7180qh0, interfaceC6123mk2, 28));
            C1413Np c1413Np = C8289uq0.O;
            InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            int i18 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai2 = C4962iQ.b;
            InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
            boolean z4 = interfaceC5041ii instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai2);
            } else {
                c7639sQ.o0();
            }
            MP mp4 = C4962iQ.f;
            Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E2);
            MP mp5 = C4962iQ.e;
            Ve3.g(c7639sQ, mp5, ab1N3);
            MP mp6 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp4;
            } else {
                mp = mp4;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i18))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
                bVar = b.a;
                AbstractC1837Rr.a(AbstractC5673l42.b(AbstractC2456Xp2.a(fillElement, ug2, new XC0(context3, z, zBooleanValue, interfaceC0139Bi0, c6517oD0, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk1O, null)), false, new ZC0(zC, strI, strI6, strI5, context3, z, zBooleanValue, interfaceC0139Bi0, c6517oD0, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk1O, c8322uy1)), c7639sQ, 0);
                AbstractC6106mg3.a(fillElement, new C2045Tr(c8590vy1, sc0, c7856tD0, c7180qh0, listI, c0482Eq2), c7639sQ, 6);
                InterfaceC3170bi1 interfaceC3170bi1B = bVar.b(c2527Yh1, c1413Np);
                WeakHashMap weakHashMap = C7930tV2.v;
                C7930tV2 c7930tV2O = UF0.o(c7639sQ);
                i6 = Eg3.f;
                InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.h(androidx.compose.foundation.layout.a.m(AbstractC8198uV2.a(interfaceC3170bi1B, new C8700wN0(c7930tV2O.k, 16 | i6)), AbstractC6785pD0.c), AbstractC6785pD0.b, 0.0f, 2), RW1.a()), false, null, new C6058mW1(0), new C2769aD0(zArr, z, c7963td0, c6517oD0, interfaceC0035Ai1, interfaceC6123mk1, 0), 3), 14, 0.0f, 2);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                if (z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai2);
                } else {
                    c7639sQ.o0();
                }
                mp3 = mp;
                Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp5, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                DA2.b(AbstractC5952m63.i(R.string.shell_intro_skip, c7639sQ), null, AbstractC7053qD0.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7053qD0.n, c7639sQ, 384, 1572864, 65530);
                c7639sQ.r(true);
                f2 = 12;
                InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(AbstractC8198uV2.a(d.d(bVar.b(c2527Yh1, C8289uq0.V), 1.0f), new C8700wN0(UF0.o(c7639sQ).k, 32 | i6)), 0.0f, 0.0f, 0.0f, f2, 7);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
                i8 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
                if (interfaceC5041ii instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, mmA);
                Ve3.g(c7639sQ, mp5, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                c7639sQ.b0(1164675001);
                if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                    AbstractC4624h83.a(AbstractC5952m63.i(R.string.shell_intro_begin, c7639sQ), new C8637w8(c7180qh0, c6517oD0, interfaceC0035Ai0, interfaceC6123mk2, 20), a.a(androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, AbstractC6785pD0.a - f2, 7), new C8086u5(c8590vy1, c7856tD0, gy.C(24), 3)), false, false, AbstractC6726p03.J(), c7639sQ, 0, 24);
                }
                c7639sQ.r(false);
                AbstractC4624h83.l(i12, 0, null, c7639sQ, ((i11 >> 21) & 14) | 48, 4);
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh1;
                i5 = i12;
            }
            AbstractC6494o8.n(i18, c7639sQ, i18, mp6);
            mp2 = C4962iQ.d;
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
            bVar = b.a;
            AbstractC1837Rr.a(AbstractC5673l42.b(AbstractC2456Xp2.a(fillElement, ug2, new XC0(context3, z, zBooleanValue, interfaceC0139Bi0, c6517oD0, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk1O, null)), false, new ZC0(zC, strI, strI6, strI5, context3, z, zBooleanValue, interfaceC0139Bi0, c6517oD0, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk1O, c8322uy1)), c7639sQ, 0);
            AbstractC6106mg3.a(fillElement, new C2045Tr(c8590vy1, sc0, c7856tD0, c7180qh0, listI, c0482Eq2), c7639sQ, 6);
            InterfaceC3170bi1 interfaceC3170bi1B2 = bVar.b(c2527Yh1, c1413Np);
            WeakHashMap weakHashMap2 = C7930tV2.v;
            C7930tV2 c7930tV2O2 = UF0.o(c7639sQ);
            i6 = Eg3.f;
            InterfaceC3170bi1 interfaceC3170bi1O2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(AbstractC7183qh3.a(d.h(androidx.compose.foundation.layout.a.m(AbstractC8198uV2.a(interfaceC3170bi1B2, new C8700wN0(c7930tV2O2.k, 16 | i6)), AbstractC6785pD0.c), AbstractC6785pD0.b, 0.0f, 2), RW1.a()), false, null, new C6058mW1(0), new C2769aD0(zArr, z, c7963td0, c6517oD0, interfaceC0035Ai1, interfaceC6123mk1, 0), 3), 14, 0.0f, 2);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O2);
            if (z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai2);
            } else {
                c7639sQ.o0();
            }
            mp3 = mp;
            Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp5, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp6);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp6);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
            DA2.b(AbstractC5952m63.i(R.string.shell_intro_skip, c7639sQ), null, AbstractC7053qD0.e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC7053qD0.n, c7639sQ, 384, 1572864, 65530);
            c7639sQ.r(true);
            f2 = 12;
            InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(AbstractC8198uV2.a(d.d(bVar.b(c2527Yh1, C8289uq0.V), 1.0f), new C8700wN0(UF0.o(c7639sQ).k, 32 | i6)), 0.0f, 0.0f, 0.0f, f2, 7);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            i8 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
            if (interfaceC5041ii instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, mmA);
            Ve3.g(c7639sQ, mp5, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
            } else {
                AbstractC6494o8.n(i8, c7639sQ, i8, mp6);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
            c7639sQ.b0(1164675001);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                AbstractC4624h83.a(AbstractC5952m63.i(R.string.shell_intro_begin, c7639sQ), new C8637w8(c7180qh0, c6517oD0, interfaceC0035Ai0, interfaceC6123mk2, 20), a.a(androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, AbstractC6785pD0.a - f2, 7), new C8086u5(c8590vy1, c7856tD0, gy.C(24), 3)), false, false, AbstractC6726p03.J(), c7639sQ, 0, 24);
            }
            c7639sQ.r(false);
            AbstractC4624h83.l(i12, 0, null, c7639sQ, ((i11 >> 21) & 14) | 48, 4);
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh1;
            i5 = i12;
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3037bD0(z, z2, c1396Nk2, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC3170bi2, i5, i2, i3);
        }
    }

    public static final boolean b(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final boolean c(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void d(int i, C7639sQ c7639sQ) {
        int i2;
        EZ0 ez0 = EZ0.R;
        c7639sQ.d0(2108468468);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(ez0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(1585431172);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = new C1396Nk2();
                c7639sQ.l0(objQ);
            }
            C1396Nk2 c1396Nk2 = (C1396Nk2) objQ;
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.R, c7639sQ, 3080, 6);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.Q, c7639sQ, 3080, 6);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, fillElement);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            b bVar = b.a;
            AbstractC3538d53.c(c1396Nk2, null, c7639sQ, 6);
            boolean z = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() || ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
            c7639sQ.b0(1631937575);
            boolean zG = c7639sQ.g(interfaceC6123mk2);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == obj) {
                objQ2 = new C1770Ra0(interfaceC6123mk2, 16);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            a(true, z, c1396Nk2, (InterfaceC0139Bi0) objQ2, C0683Go0.t0, ez0, null, 0, c7639sQ, (i3 & 14) | 24960 | ((i3 << 12) & 458752), 192);
            boolean z2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() || ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
            c7639sQ.b0(1631943732);
            boolean zG2 = c7639sQ.g(interfaceC6123mk1) | c7639sQ.g(interfaceC6123mk2);
            Object objQ3 = c7639sQ.Q();
            if (zG2 || objQ3 == obj) {
                objQ3 = new C6643oh(interfaceC6123mk1, interfaceC6123mk2, 7);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1B = bVar.b(c2527Yh1, C8289uq0.Q);
            WeakHashMap weakHashMap = C7930tV2.v;
            AbstractC4624h83.i(0, c7639sQ, (InterfaceC0035Ai0) objQ3, androidx.compose.foundation.layout.a.m(AbstractC8198uV2.a(interfaceC3170bi1B, new C8700wN0(UF0.o(c7639sQ).k, Eg3.f | 16)), AbstractC6785pD0.c), z2);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 23);
        }
    }

    public static final void e(boolean[] zArr, boolean z, C7963td0 c7963td0, C6517oD0 c6517oD0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1, String str) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("INTRO done how=" + str + " replay=" + z + " t=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c7963td0.a)}, 1)) + " touched=" + c(interfaceC6123mk1));
        c6517oD0.d();
        interfaceC0035Ai0.a();
    }

    public static final void f(Context context, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C6517oD0 c6517oD0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        if (((Boolean) interfaceC6123mk1.getValue()).booleanValue() || ((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        interfaceC6123mk1.setValue(bool);
        boolean zB = AbstractC3429cg3.b(context);
        boolean z3 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue() || zB;
        File file = AbstractC3806e6.a;
        AbstractC8442vP2.j(AbstractC2868ab2.d("INTRO touched replay=", " muted=", " reduced=", z, z3), z2);
        if (zB) {
            interfaceC0139Bi0.k(bool);
        }
        c6517oD0.o = true;
        c6517oD0.p = z3;
        c6517oD0.w = true;
        c6517oD0.e();
    }

    public static final Typeface g(InterfaceC7175qg0 interfaceC7175qg0, ZA2 za2) {
        Object nu1;
        try {
            C7192qj2 c7192qj2 = za2.a;
            AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
            if (abstractC7442rg0 == null) {
                abstractC7442rg0 = AbstractC7442rg0.P;
            }
            C1794Rg0 c1794Rg0 = c7192qj2.c;
            if (c1794Rg0 == null) {
                c1794Rg0 = C1794Rg0.S;
            }
            Object value = ((C7710sg0) interfaceC7175qg0).b(abstractC7442rg0, c1794Rg0, 0, 1).getValue();
            nu1 = value instanceof Typeface ? (Typeface) value : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Typeface typeface = (Typeface) (nu1 instanceof NU1 ? null : nu1);
        return typeface == null ? Typeface.create(Typeface.SANS_SERIF, 0) : typeface;
    }
}
