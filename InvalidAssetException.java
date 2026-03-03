class InvalidAssetException extends Exception{

    public InvalidAssetException(String assetName){

        super("Invalid or null asset: " + assetName);

    }
}