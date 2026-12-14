package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Dh3 {
    public static C6986pz0 a;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(15.5f, 14.0f);
        c0724Gy1.f(-0.79f);
        c0724Gy1.h(-0.28f, -0.27f);
        c0724Gy1.d(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        c0724Gy1.d(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
        c0724Gy1.d(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
        c0724Gy1.d(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
        c0724Gy1.d(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
        c0724Gy1.h(0.27f, 0.28f);
        c0724Gy1.m(0.79f);
        c0724Gy1.h(4.25f, 4.25f);
        c0724Gy1.d(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        c0724Gy1.d(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        c0724Gy1.g(15.5f, 14.0f);
        c0724Gy1.b();
        c0724Gy1.i(9.5f, 14.0f);
        c0724Gy1.c(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        c0724Gy1.j(7.01f, 5.0f, 9.5f, 5.0f);
        c0724Gy1.j(14.0f, 7.01f, 14.0f, 9.5f);
        c0724Gy1.j(11.99f, 14.0f, 9.5f, 14.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static C9219yJ c(int i, List list, boolean z) {
        if (list.isEmpty()) {
            return new C9219yJ("", "", true);
        }
        if (z) {
            return new C9219yJ("", AbstractC0094Ax.h("(Dhyaan do: ", list.size(), " badlaav file me apply nahi ho paaye — ", AbstractC6552oM.Q(AbstractC6552oM.l0(list, 3), "; ", null, null, null, 62), ".)"), true);
        }
        return new C9219yJ(AbstractC6079mb1.f("[EDIT LAGI HI NAHI — DONE se pehle theek karo]\n", i > 0 ? AbstractC1329Mu.g("Kuch edits lag gayi, par ye ", list.size(), " nahi lagi:") : "Is turn ki koi bhi edit file me apply nahi hui:", "\n", AbstractC6552oM.Q(AbstractC6552oM.l0(list, 6), "\n", null, null, DG.c0, 30), "\nMatlab jo tumne kaha wo project me abhi hai hi nahi. Jis file me badlaav chahiye use pehle READ karo, phir ya WRITE se poori file likho, ya SEARCH block me file ka asli text hu-ba-hu (character by character, indent ke saath) quote karo. Uske baad DONE bolo."), "", false);
    }
}
