package edu.tric.danielyoo.Shared;

//explanation for these wallkick vectors explained here:
//for more information on t-spin: https://harddrop.com/wiki/T-Spin
//essentially test vectors to shift the pieces when rotation at its current position fails
//enables t-spinning as well as kicking from the side of the walls
public enum Wallkick {
    ROTATION_VECTORS(new Vector2[][]{
        {
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0)
        },
        {
            new Vector2(0, 0),
            new Vector2(1, 0),
            new Vector2(1, 1),
            new Vector2(0, -2),
            new Vector2(1, -2)
        },
        {
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, 0)
        },
        {
            new Vector2(0, 0),
            new Vector2(-1, 0),
            new Vector2(-1, 1),
            new Vector2(0, -2),
            new Vector2(-1, -2)
        }
    }),

    I_ROTATION_VECTORS(new Vector2[][]{
        {
            new Vector2(0, 0),
            new Vector2(-1, 0),
            new Vector2(2, 0),
            new Vector2(-1, 0),
            new Vector2(2, 0)
        },
        {
            new Vector2(-1, 0),
            new Vector2(0, 0),
            new Vector2(0, 0),
            new Vector2(0, -1),
            new Vector2(0, 2)
        },
        {
            new Vector2(-1, -1),
            new Vector2(0, 0),
            new Vector2(1, -1),
            new Vector2(-2, -1),
            new Vector2(-2, 0)
        },
        {
            new Vector2(0, -1),
            new Vector2(0, -1),
            new Vector2(0, -1),
            new Vector2(0, 1),
            new Vector2(0, -2)
        }
    });

    private Vector2[][] vectors;

    Wallkick(Vector2[][] vectors) {
        this.vectors = vectors;
    }

    public Vector2[][] getVectors() {
        return vectors;
    }
}
