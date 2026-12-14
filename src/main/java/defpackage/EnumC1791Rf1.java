package defpackage;

/* JADX INFO: renamed from: Rf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1791Rf1 implements InterfaceC8965xM1 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(0),
    DATA_MESSAGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);

    public final int O;

    EnumC1791Rf1(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC8965xM1
    public final int getNumber() {
        return this.O;
    }
}
