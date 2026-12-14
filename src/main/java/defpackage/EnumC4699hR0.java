package defpackage;

/* JADX INFO: renamed from: hR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4699hR0 implements InterfaceC8965xM1 {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);

    public final int O;

    EnumC4699hR0(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC8965xM1
    public final int getNumber() {
        return this.O;
    }
}
