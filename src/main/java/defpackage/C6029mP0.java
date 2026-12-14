package defpackage;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: mP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6029mP0 {
    public final String a;
    public final boolean b;
    public long c;
    public GO0 d;
    public long e;
    public final CharsetDecoder f;
    public byte[] g;
    public final StringBuilder h;
    public boolean i;
    public final String j;

    public C6029mP0(String str, boolean z) {
        this.a = str;
        this.b = z;
        CharsetDecoder charsetDecoderNewDecoder = SD.a.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        this.g = new byte[0];
        this.h = new StringBuilder();
        this.i = !z;
        this.j = AbstractC6079mb1.e("#MAYA_LIVE1 end ", str, " ");
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0251  */
    public final String a(byte[] bArr, long j) {
        byte[] bArr2;
        Long lK;
        GO0 go0;
        FO0 fo0;
        Object next;
        byte[] bArrI = bArr;
        if (this.d != null) {
            return "";
        }
        long j2 = this.c;
        if (j < j2) {
            bArrI = AbstractC0450Ei.r(bArrI, (int) AbstractC9316yf3.f(j2 - j, bArrI.length), bArrI.length);
        } else if (j > j2) {
            b(j);
        }
        this.c += (long) bArrI.length;
        if (bArrI.length == 0) {
            return "";
        }
        byte[] bArr3 = this.g;
        if (bArr3.length != 0) {
            bArrI = AbstractC0450Ei.I(bArr3, bArrI);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrI);
        CharBuffer charBufferAllocate = CharBuffer.allocate(bArrI.length + 8);
        this.f.decode(byteBufferWrap, charBufferAllocate, false);
        if (byteBufferWrap.hasRemaining()) {
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
        } else {
            bArr2 = new byte[0];
        }
        this.g = bArr2;
        charBufferAllocate.flip();
        String string = charBufferAllocate.toString();
        StringBuilder sb = this.h;
        sb.append(string);
        if (!this.i) {
            int iIndexOf = sb.indexOf("\n");
            if (iIndexOf >= 0) {
                List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(sb.substring(0, iIndexOf)).toString(), new char[]{' '}, 0, 6);
                if (listD0.size() >= 6 && AbstractC2894ag3.b(listD0.get(0), "#MAYA_LIVE1") && AbstractC2894ag3.b(listD0.get(1), "begin")) {
                    List<String> listD = AbstractC6552oM.D(listD0, 4);
                    ArrayList arrayList = new ArrayList();
                    for (String str : listD) {
                        int iK = AbstractC5868ln2.K(str, '=', 0, false, 6);
                        C5911ly1 c5911ly1 = iK > 0 ? new C5911ly1(str.substring(0, iK), str.substring(iK + 1)) : null;
                        if (c5911ly1 != null) {
                            arrayList.add(c5911ly1);
                        }
                    }
                    Map mapK = PU0.k(arrayList);
                    String str2 = (String) listD0.get(2);
                    UF0 uf0 = IO0.P;
                    String str3 = (String) listD0.get(3);
                    uf0.getClass();
                    Iterator it = IO0.T.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!AbstractC2894ag3.b(((IO0) next).O, str3));
                    IO0 io0 = (IO0) next;
                    IO0 io1 = io0 == null ? IO0.TERMUX : io0;
                    String str4 = (String) mapK.get("wd");
                    String strF = str4 != null ? Lh3.f(str4) : null;
                    String str5 = strF == null ? "" : strF;
                    String str6 = (String) mapK.get("cmd");
                    String strF2 = str6 != null ? Lh3.f(str6) : null;
                    fo0 = new FO0(str2, io1, str5, strF2 == null ? "" : strF2, AbstractC2894ag3.b(mapK.get("cut"), "1"));
                } else {
                    fo0 = null;
                }
                if (fo0 != null) {
                    sb.delete(0, iIndexOf + 1);
                }
                this.i = true;
            } else {
                if (sb.length() < 8192 && AbstractC5868ln2.g0(sb, AbstractC5868ln2.p0(sb.length(), "#MAYA_LIVE1"))) {
                    return "";
                }
                this.i = true;
            }
        }
        if (!this.b) {
            int length = sb.length();
            if (length <= 0) {
                return "";
            }
            String strSubstring = sb.substring(0, length);
            sb.delete(0, length);
            return strSubstring;
        }
        String str7 = this.j;
        int iIndexOf2 = sb.indexOf(str7);
        if (iIndexOf2 < 0) {
            int length2 = sb.length();
            int iMin = Math.min(str7.length() - 1, sb.length());
            loop3: while (true) {
                if (iMin <= 0) {
                    iMin = 0;
                    break;
                }
                int length3 = sb.length() - iMin;
                int i = 0;
                while (true) {
                    if (i >= iMin) {
                        break loop3;
                    }
                    if (sb.charAt(length3 + i) != str7.charAt(i)) {
                        break;
                    }
                    i++;
                }
                iMin--;
            }
            int i2 = length2 - iMin;
            if (i2 <= 0) {
                return "";
            }
            String strSubstring2 = sb.substring(0, i2);
            sb.delete(0, i2);
            return strSubstring2;
        }
        int iIndexOf3 = sb.indexOf("\n", iIndexOf2);
        if (iIndexOf3 < 0) {
            if (iIndexOf2 <= 0) {
                return "";
            }
            String strSubstring3 = sb.substring(0, iIndexOf2);
            sb.delete(0, iIndexOf2);
            return strSubstring3;
        }
        String strSubstring4 = sb.substring(iIndexOf2, iIndexOf3);
        StringBuilder sb2 = new StringBuilder("#MAYA_LIVE1 end ");
        String str8 = this.a;
        String strH = NK.h(sb2, str8, " ");
        int iL = AbstractC5868ln2.L(strSubstring4, strH, 0, false, 6);
        if (iL < 0) {
            go0 = null;
        } else {
            List<String> listD1 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strSubstring4.substring(strH.length() + iL)).toString(), new char[]{' '}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (String str9 : listD1) {
                int iK2 = AbstractC5868ln2.K(str9, '=', 0, false, 6);
                C5911ly1 c5911ly2 = iK2 > 0 ? new C5911ly1(str9.substring(0, iK2), str9.substring(iK2 + 1)) : null;
                if (c5911ly2 != null) {
                    arrayList2.add(c5911ly2);
                }
            }
            Map mapK2 = PU0.k(arrayList2);
            String str10 = (String) mapK2.get("us");
            if (str10 == null || (lK = AbstractC7743sn2.k(str10)) == null) {
                lK = null;
            } else {
                long jLongValue = lK.longValue();
                if (1 > jLongValue || jLongValue >= 604800000001L) {
                    lK = null;
                }
            }
            String str11 = (String) mapK2.get("rc");
            go0 = new GO0(str8, str11 != null ? AbstractC7743sn2.j(10, str11) : null, lK);
        }
        this.d = go0;
        String strSubstring5 = sb.substring(0, iIndexOf2);
        sb.setLength(0);
        return strSubstring5;
    }

    public final void b(long j) {
        long j2 = this.c;
        if (j <= j2) {
            return;
        }
        this.e = (j - j2) + this.e;
        this.c = j;
        this.g = new byte[0];
        this.f.reset();
        this.i = true;
    }
}
