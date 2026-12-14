package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X90 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0835Ia0 Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X90(C0835Ia0 c0835Ia0, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = c0835Ia0;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        C8322uy1 c8322uy1 = this.R;
        C0835Ia0 c0835Ia0 = this.Q;
        switch (this.P) {
            case 0:
                AbstractC6494o8.p(c0835Ia0.a, "touch_guard_face", true);
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 1:
                AbstractC6494o8.p(c0835Ia0.a, "guardian_face", true);
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 2:
                C7057qE0 c7057qE0 = EnumC7453ri1.Q;
                c0835Ia0.c(5, 12);
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 3:
                C7057qE0 c7057qE1 = EnumC7453ri1.Q;
                c0835Ia0.c(4, 10);
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 4:
                C7057qE0 c7057qE2 = EnumC7453ri1.Q;
                c0835Ia0.c(0, 24);
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 5:
                c0835Ia0.a.edit().putString("watch_lens", "back".equals("front") ? "front" : "back").apply();
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 6:
                c0835Ia0.a.edit().putString("watch_lens", "front".equals("front") ? "front" : "back").apply();
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 7:
                AbstractC6494o8.p(c0835Ia0.a, "liveness", false);
                F73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 8:
                C7191qj1 c7191qj1 = EnumC0627Ga0.Q;
                c0835Ia0.a.edit().putString("relock", "every").apply();
                F73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 9:
                C7191qj1 c7191qj2 = EnumC0627Ga0.Q;
                c0835Ia0.a.edit().putString("relock", "1m").apply();
                F73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            default:
                C7191qj1 c7191qj3 = EnumC0627Ga0.Q;
                c0835Ia0.a.edit().putString("relock", "5m").apply();
                F73.c(c8322uy1.h() + 1, c8322uy1);
                break;
        }
        return ug2;
    }
}
