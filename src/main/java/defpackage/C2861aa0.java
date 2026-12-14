package defpackage;

/* JADX INFO: renamed from: aa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2861aa0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0835Ia0 Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2861aa0(C0835Ia0 c0835Ia0, C8322uy1 c8322uy1, int i) {
        super(1);
        this.P = i;
        this.Q = c0835Ia0;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC6494o8.p(this.Q.a, "guardian_photo", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy1 = this.R;
                A73.c(c8322uy1.h() + 1, c8322uy1);
                break;
            case 1:
                AbstractC6494o8.p(this.Q.a, "hello_on", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy2 = this.R;
                A73.c(c8322uy2.h() + 1, c8322uy2);
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0835Ia0 c0835Ia0 = this.Q;
                AbstractC6494o8.p(c0835Ia0.a, "open_greet_on", zBooleanValue);
                if (zBooleanValue) {
                    c0835Ia0.a.edit().putLong("open_greet_at", 0L).apply();
                }
                C8322uy1 c8322uy3 = this.R;
                A73.c(c8322uy3.h() + 1, c8322uy3);
                break;
            case 3:
                AbstractC6494o8.p(this.Q.a, "hello_talk", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy4 = this.R;
                A73.c(c8322uy4.h() + 1, c8322uy4);
                break;
            case 4:
                AbstractC6494o8.p(this.Q.a, "watch_telegram", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy5 = this.R;
                A73.c(c8322uy5.h() + 1, c8322uy5);
                break;
            case 5:
                AbstractC6494o8.p(this.Q.a, "watch_known", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy6 = this.R;
                A73.c(c8322uy6.h() + 1, c8322uy6);
                break;
            case 6:
                AbstractC6494o8.p(this.Q.a, "watch_say_stranger", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy7 = this.R;
                A73.c(c8322uy7.h() + 1, c8322uy7);
                break;
            default:
                AbstractC6494o8.p(this.Q.a, "intruder_photos", ((Boolean) obj).booleanValue());
                C8322uy1 c8322uy8 = this.R;
                F73.c(c8322uy8.h() + 1, c8322uy8);
                break;
        }
        return UG2.a;
    }
}
