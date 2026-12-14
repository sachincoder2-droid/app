package defpackage;

import android.content.Context;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import androidx.compose.foundation.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class G93 {
    public static final void a(S72 s72, C5412k6 c5412k6, int i, KF0 kf0, C7639sQ c7639sQ, int i2) {
        c7639sQ.d0(1033517988);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        int iC = c(context, c5412k6);
        c7639sQ.b0(654355263);
        boolean z = (((i2 & 896) ^ 384) > 256 && c7639sQ.e(i)) || (i2 & 384) == 256;
        Object objQ = c7639sQ.Q();
        if (z || objQ == C6300nQ.a) {
            C7324rE0 c7324rE0 = EnumC2427Xi1.R;
            String strF = AbstractC0094Ax.f(context, "maya_agentic", 0, "live_voice_model", null);
            c7324rE0.getClass();
            EnumC2427Xi1 enumC2427Xi1F = C7324rE0.F(strF);
            EnumC2427Xi1 enumC2427Xi1 = AbstractC2531Yi1.a;
            AbstractC2531Yi1.a = enumC2427Xi1F;
            objQ = T03.h(enumC2427Xi1F, H53.Y);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        AbstractC2904ai3.j(Hf3.a(), AbstractC5952m63.i(R.string.settings_voice_mouth_title, c7639sQ), null, null, 0L, null, false, "voice_engine.mouth", ZF2.m(1405684387, c7639sQ, new C8905x8(s72, c5412k6, i, kf0, iC, context, (InterfaceC6123mk1) objQ)), c7639sQ, 113246208, 124);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6752p6(s72, c5412k6, i, kf0, i2, 1);
        }
    }

    public static final void b(String str, boolean z, InterfaceC3170bi1 interfaceC3170bi1, C8637w8 c8637w8, C7639sQ c7639sQ, int i) {
        int i2;
        long jB;
        long j;
        long j2;
        c7639sQ.d0(-675603878);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c8637w8) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            QW1 qw1B = RW1.b(C4506gi.b().P * 14);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1, qw1B);
            if (z) {
                c4506gi.a();
                jB = C8427vM.b(0.18f, C4506gi.c().k);
            } else {
                jB = C8427vM.g;
            }
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, jB, AbstractC5416k63.a);
            float f = 1;
            if (z) {
                c4506gi.a();
                j = C4506gi.c().k;
            } else {
                c4506gi.a();
                j = C4506gi.c().j;
            }
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(a.e(C4401gJ2.b(f, j, interfaceC3170bi1B, qw1B), false, null, null, c8637w8, 7), 0.0f, 10, 1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            if (z) {
                c4506gi.a();
                j2 = C4506gi.c().p;
            } else {
                c4506gi.a();
                j2 = C4506gi.c().q;
            }
            DA2.b(str, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i2 & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(str, z, interfaceC3170bi1, c8637w8, i, 0);
        }
    }

    public static final int c(Context context, C5412k6 c5412k6) {
        int i;
        int[] iArrD = AbstractC0094Ax.D(6);
        int length = iArrD.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i2];
            if (AbstractC6494o8.a(i).equals(c5412k6.h)) {
                break;
            }
            i2++;
        }
        if (i == 0) {
            i = 1;
        }
        if (i == 4 || i == 5) {
            return 1;
        }
        if (i != 6 || (AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c5412k6.b).toString(), '/'), "maya-plan://agentic") && context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false))) {
            return i;
        }
        return 1;
    }

    public static String d(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : AbstractC5868ln2.d0(str, new char[]{'/'}, 0, 6)) {
            if (str2.length() != 0 && !str2.equals(".")) {
                if (!str2.equals("..")) {
                    arrayList.add(str2);
                } else if (!arrayList.isEmpty()) {
                    NK.k(arrayList, 1);
                }
            }
        }
        return "/".concat(AbstractC6552oM.Q(arrayList, "/", null, null, null, 62));
    }

    public static String e(C9591zh0 c9591zh0, String str) {
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("freeAskRefusal", new C5911ly1("thing", c9591zh0.a()), new C5911ly1("tool", str));
        return strC == null ? AbstractC6079mb1.f("[FREE MODE: ", str, " nahi chala, user ne licence wala kaam maanga] Bas ye ek line bolo: \"", AbstractC6079mb1.e("Ye ", c9591zh0.a(), " licence me milta hai; free mode me ye nahi ho paata."), "\" Na daam, na 'ho gaya', na bye; koi aur tool nahi.") : strC;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    public static String f(String str) {
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'')).toString();
        if (string.length() == 0) {
            return d("/data/data/com.termux/files/home/.maya");
        }
        if (string.equals("~") || string.equals("~/")) {
            string = "/data/data/com.termux/files/home";
        } else if (AbstractC8011tn2.u(string, "~/", false)) {
            string = "/data/data/com.termux/files/home/".concat(AbstractC5868ln2.X("~/", string));
        } else if (string.equals("$HOME") || string.equals("${HOME}")) {
            string = "/data/data/com.termux/files/home";
        } else if (AbstractC8011tn2.u(string, "$HOME/", false)) {
            string = "/data/data/com.termux/files/home/".concat(AbstractC5868ln2.X("$HOME/", string));
        } else if (AbstractC8011tn2.u(string, "${HOME}/", false)) {
            string = "/data/data/com.termux/files/home/".concat(AbstractC5868ln2.X("${HOME}/", string));
        }
        if (!AbstractC8011tn2.u(string, "/", false)) {
            string = "/data/data/com.termux/files/home/.maya/".concat(string);
        }
        return d(string);
    }

    public static boolean g() {
        Object nu1;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            MediaCodecList mediaCodecList = new MediaCodecList(0);
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/opus", 24000, 1);
            mediaFormatCreateAudioFormat.setInteger("bitrate", 32000);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 65536);
            nu1 = Boolean.valueOf(mediaCodecList.findEncoderForFormat(mediaFormatCreateAudioFormat) != null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
