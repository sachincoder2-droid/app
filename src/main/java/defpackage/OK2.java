package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class OK2 {
    public static final List a = AbstractC6820pM.i(new MK2(R.string.shell_vibes_favourite_title, R.string.shell_vibes_favourite_sub, "🎧", "Mera favourite gaana bajao"), new MK2(R.string.shell_vibes_chill_title, R.string.shell_vibes_chill_sub, "🌙", "Koi chill lo-fi gaana bajao, relax karna hai"), new MK2(R.string.shell_vibes_study_title, R.string.shell_vibes_study_sub, "📚", "Padhai ke liye focus music bajao"), new MK2(R.string.shell_vibes_sad_title, R.string.shell_vibes_sad_sub, "🥺", "Koi sad song bajao, mood thoda off hai"), new MK2(R.string.shell_vibes_gym_title, R.string.shell_vibes_gym_sub, "🔥", "Gym ke liye high-energy gaana bajao"), new MK2(R.string.shell_vibes_romantic_title, R.string.shell_vibes_romantic_sub, "💕", "Koi romantic gaana bajao"), new MK2(R.string.shell_vibes_party_title, R.string.shell_vibes_party_sub, "🎉", "Koi party wala dance gaana bajao"), new MK2(R.string.shell_vibes_music_app_title, R.string.shell_vibes_music_app_sub, "▶️", "Mera music app kholo"));

    public static final void a(long j, C6742p4 c6742p4, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1843684575);
        if ((i & 14) == 0) {
            i2 = i | (c7639sQ.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c6742p4) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2234Vm0 c2234Vm0 = new C2234Vm0(2);
            FillElement fillElement = d.c;
            float f = 16;
            C2175Ux1 c2175Ux1 = new C2175Ux1(f, f, f, f);
            float f2 = 12;
            C7184qi c7184qiG = AbstractC8255ui.g(f2);
            C7184qi c7184qiG2 = AbstractC8255ui.g(f2);
            c7639sQ.b0(-2099731671);
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objQ = c7639sQ.Q();
            if (z || objQ == C6300nQ.a) {
                objQ = new C3252c20(c6742p4, j, 9);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC2899ah3.a(c2234Vm0, fillElement, null, c2175Ux1, false, c7184qiG2, c7184qiG, null, false, (InterfaceC0139Bi0) objQ, c7639sQ, 1772592);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0579Fo0(j, c6742p4, i, 3);
        }
    }
}
