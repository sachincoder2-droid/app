package defpackage;

/* JADX INFO: renamed from: Sf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1895Sf1 implements InterfaceC8965xM1 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_OS(0),
    ANDROID(1),
    /* JADX INFO: Fake field, exist only in values array */
    IOS(2),
    /* JADX INFO: Fake field, exist only in values array */
    WEB(3);

    public final int O;

    EnumC1895Sf1(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC8965xM1
    public final int getNumber() {
        return this.O;
    }
}
