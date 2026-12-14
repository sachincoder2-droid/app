package defpackage;

/* JADX INFO: renamed from: p32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6740p32 extends HH0 implements InterfaceC0867Ii0 {
    public final /* synthetic */ C7811t32 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6740p32(C7811t32 c7811t32) {
        super(6);
        this.P = c7811t32;
    }

    @Override // defpackage.InterfaceC0867Ii0
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj2;
        long j = ((C1935Sp1) obj3).a;
        long j2 = ((C1935Sp1) obj4).a;
        C7811t32 c7811t32 = this.P;
        long jA = C7811t32.a(c7811t32, interfaceC7876tI0, j);
        long jA2 = C7811t32.a(c7811t32, interfaceC7876tI0, j2);
        c7811t32.l(zBooleanValue);
        return Boolean.valueOf(c7811t32.o(jA, jA2, ((Boolean) obj5).booleanValue(), (S22) obj6));
    }
}
