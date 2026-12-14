package defpackage;

/* JADX INFO: renamed from: Vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2265Vu extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2265Vu() {
        super(1);
        this.P = 7;
        this.Q = C9557za1.Q;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        switch (this.P) {
            case 0:
                JI0 ji0 = (JI0) obj;
                this.Q.k(ji0);
                ji0.b();
                return UG2.a;
            case 1:
                return new C5398k30((EnumC5666l30) obj, this.Q);
            case 2:
                long j = ((C3568dC0) obj).a;
                return new C3568dC0(Mf3.a((int) (j >> 32), ((Number) this.Q.k(Integer.valueOf((int) (j & 4294967295L)))).intValue()));
            case 3:
                long j2 = ((C3568dC0) obj).a;
                return new C3568dC0(Mf3.a((int) (j2 >> 32), ((Number) this.Q.k(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()));
            case 4:
                return new WB0(Kf3.a(0, ((Number) this.Q.k(Integer.valueOf((int) (((C3568dC0) obj).a & 4294967295L)))).intValue()));
            case 5:
                return new WB0(Kf3.a(0, ((Number) this.Q.k(Integer.valueOf((int) (((C3568dC0) obj).a & 4294967295L)))).intValue()));
            case 6:
                C0549Fg2 c0549Fg2 = (C0549Fg2) obj;
                synchronized (AbstractC0757Hg2.b) {
                    i = AbstractC0757Hg2.d;
                    AbstractC0757Hg2.d = i + 1;
                }
                return new YN1(i, c0549Fg2, this.Q);
            case 7:
                ZH0 zh0 = (ZH0) obj;
                int iC = AbstractC0094Ax.C(zh0.b);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.Q;
                long j3 = zh0.e;
                String str = zh0.a;
                if (iC == 0) {
                    return "'" + str + "' wala kaam HO CHUKA hai (" + interfaceC0139Bi0.k(Long.valueOf(j3)) + " pe).";
                }
                if (iC == 1) {
                    return AbstractC6079mb1.e("'", str, "' wala kaam NAHI hua: Send / call se pehle hi ruk gaya, kuch bheja ya lagaya NAHI gaya.");
                }
                String str2 = zh0.c;
                if (iC != 2) {
                    if (iC == 3) {
                        return AbstractC1258Mc0.j("'", str, "' wala kaam NAHI hua - us tool ka apna jawab ye tha: ", str2);
                    }
                    throw new C6288nN();
                }
                return "'" + str + "' wala kaam " + interfaceC0139Bi0.k(Long.valueOf(j3)) + " pe shuru hua tha (button dab chuka tha), par pakka pata NAHI ki poora hua ya nahi: " + str2;
            case 8:
                return (Boolean) this.Q.k(((C3859eI0) obj).b);
            case 9:
                return this.Q.k(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 10:
                this.Q.k(Integer.valueOf((int) ((Number) obj).floatValue()));
                return UG2.a;
            case 11:
                this.Q.k(Integer.valueOf(AbstractC7404rY0.l(((Number) obj).floatValue() / 10.0f) * 10));
                return UG2.a;
            case 12:
                this.Q.k(Integer.valueOf((int) ((Number) obj).floatValue()));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(!((Boolean) this.Q.k(((C8169uO1) obj).a)).booleanValue());
            case TYPE_ENUM_VALUE:
                C8169uO1 c8169uO1 = (C8169uO1) obj;
                return "- (" + this.Q.k(Long.valueOf(c8169uO1.b)) + (AbstractC2894ag3.b(c8169uO1.c, "doc") ? ", document" : "") + ") " + c8169uO1.a;
            case TYPE_SFIXED32_VALUE:
                AbstractC0133Bg2 abstractC0133Bg2 = (AbstractC0133Bg2) this.Q.k((C0549Fg2) obj);
                synchronized (AbstractC0757Hg2.b) {
                    AbstractC0757Hg2.c = AbstractC0757Hg2.c.i(abstractC0133Bg2.d());
                }
                return abstractC0133Bg2;
            case 16:
                return this.Q.k(Long.valueOf(((Number) obj).longValue()));
            default:
                return (CharSequence) this.Q.k((String) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2265Vu(int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = i;
        this.Q = interfaceC0139Bi0;
    }
}
