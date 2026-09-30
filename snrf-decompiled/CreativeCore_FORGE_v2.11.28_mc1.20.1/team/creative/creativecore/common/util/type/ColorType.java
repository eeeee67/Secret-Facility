/*
 * Decompiled with CFR 0.152.
 */
package team.creative.creativecore.common.util.type;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
public enum ColorType {
    RED{

        @Override
        public int getBrightest() {
            return -16777216;
        }
    }
    ,
    GREEN{

        @Override
        public int getBrightest() {
            return 0xFF0000;
        }
    }
    ,
    BLUE{

        @Override
        public int getBrightest() {
            return 65280;
        }
    }
    ,
    ALPHA{

        @Override
        public int getBrightest() {
            return 255;
        }
    };


    public abstract int getBrightest();
}

