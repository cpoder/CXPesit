

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import com.sterlingcommerce.cx.sdk.*;
// --- <<IS-END-IMPORTS>> ---

public final class cxpesit

{
	// ---( internal utility methods )---

	final static cxpesit _instance = new cxpesit();

	static cxpesit _newInstance() { return new cxpesit(); }

	static cxpesit _cast(Object o) { return (cxpesit)o; }

	// ---( server methods )---




	public static final void connect (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(connect)>> ---
		// @sigtype java 3.5
		// [i] field:0:required login
		// [i] field:0:required password
		// [i] field:0:required cxhost
		// [i] field:0:required cxport
		// [o] object:0:required cxserver
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	login = IDataUtil.getString( pipelineCursor, "login" );
			String	password = IDataUtil.getString( pipelineCursor, "password" );
			String	host = IDataUtil.getString( pipelineCursor, "cxhost" );
			String	port = IDataUtil.getString( pipelineCursor, "cxport" );
		pipelineCursor.destroy();
		
		// pipeline
		try {
			CxServer server = new CxServer( host, Integer.parseInt(port), login, password.toCharArray(), "TCPIP", 0, true, 0);
			IDataCursor out = pipeline.getCursor();
			IDataUtil.put(out, "cxserver", server);
		} catch(Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void disconnect (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(disconnect)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		pipelineCursor.destroy();
		
		// pipeline
		try {
			cxserver.disconnect();
		} catch (Exception e) {
			throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void getActiveTransfer (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getActiveTransfer)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [i] field:0:required requestNumber
		// [o] field:0:required fileName
		// [o] field:0:required CtreeReturnCode
		// [o] field:0:required partnerName
		// [o] field:0:required physicalName
		// [o] field:0:required nrc
		// [o] field:0:required prc
		// [o] field:0:required requestor
		// [o] field:0:required src
		// [o] field:0:required transferDestination
		// [o] field:0:required transferOrigin
		// [o] object:0:required transferBeginningDate
		// [o] object:0:required transferDirection
		// [o] field:0:required trc
		// [o] object:0:required status
		// [o] field:0:required userDataReceived
		// [o] field:0:required userDataSent
		// [o] field:0:required userRequestId
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		String requestNumber = IDataUtil.getString( pipelineCursor, "requestNumber" );
		pipelineCursor.destroy();
		
		try {
		      CxActiveTransfer result = cxserver.getActiveTransfer(requestNumber);
		      IDataCursor out = pipeline.getCursor();
		      IDataUtil.put(out, "fileName", result.getFileName());
		      IDataUtil.put(out, "CtreeReturnCode", result.getCtreeReturnCode());
		      IDataUtil.put(out, "partnerName", result.getPartnerName());
		      IDataUtil.put(out, "physicalName", result.getPhysicalName());
		      IDataUtil.put(out, "nrc", result.getNrc());
		      IDataUtil.put(out, "prc", result.getPrc());
		      IDataUtil.put(out, "requestor", result.getRequestor());
		      IDataUtil.put(out, "src", result.getSrc());
		      IDataUtil.put(out, "transferDestination", result.getTransferDestination());
		      IDataUtil.put(out, "transferOrigin", result.getTransferOrigin());
		      IDataUtil.put(out, "transferBeginningDate", result.getTransferBeginningDate());
		      IDataUtil.put(out, "transferDirection", result.getTransferDirection());
		      IDataUtil.put(out, "trc", result.getTrc());
		      IDataUtil.put(out, "status", result.getStatus());
		      IDataUtil.put(out, "userDataReceived", result.getUserDataReceived());
		      IDataUtil.put(out, "userDataSent", result.getUserDataSent());
		      IDataUtil.put(out, "userRequestId", result.getUserRequestId());
		} catch (Exception e) {
			throw new ServiceException(e); 
		}
		// --- <<IS-END>> ---

                
	}



	public static final void getFiles (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getFiles)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [o] field:1:required files
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		pipelineCursor.destroy();
		
		try {
		String[] files = cxserver.listFiles();
		IDataCursor out = pipeline.getCursor();
		IDataUtil.put(out, "files", files);
		} catch (Exception e) {
		throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void getPartners (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(getPartners)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [o] field:1:required partners
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		pipelineCursor.destroy();
		
		try {
		String[] partners = cxserver.listPartners();
		IDataCursor out = pipeline.getCursor();
		IDataUtil.put(out, "parners", partners);
		} catch (Exception e) {
		throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}



	public static final void selectActivity (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(selectActivity)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [i] field:0:required OSType {"WINDOWS","UNIX","OS390"}
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		String osType = IDataUtil.getString( pipelineCursor, "OSType" );
		try {
			CxActivityFilter filter = new CxActivityFilter(osType);
			CxActivityListElement[] results = cxserver.selectActivity(filter);
		  IDataCursor out = pipeline.getCursor();
		  IData[] activityListElements = new IData[results.length];
		  int c = 0;
		  for (CxActivityListElement result: results) {
			  IData activityListElement = IDataFactory.create();
			  IDataCursor cursor = activityListElement.getCursor();
			  IDataUtil.put(cursor, "fileName", result.getFileName());
			  IDataUtil.put(cursor, "partnerName", result.getPartnerName());
			  IDataUtil.put(cursor, "requestNumber", result.getRequestNumber());
			  IDataUtil.put(cursor, "requestor", result.getRequestor());
			  IDataUtil.put(cursor, "userRequestId", result.getUserRequestId());
			  IDataUtil.put(cursor, "status", result.getStatus());
			  IDataUtil.put(cursor, "transerDirection", result.getTransferDirection());
			  IDataUtil.put(cursor, "typeOfUser", result.getTypeOfUser());
			  activityListElements[c++] = activityListElement;
		  }
		  IDataUtil.put(out, "result", activityListElements);
		} catch (Exception e) {
			throw new ServiceException(e); 
		}
		// --- <<IS-END>> ---

                
	}



	public static final void submitEERPRequest (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(submitEERPRequest)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [i] field:0:required partnerName
		// [i] field:0:required requestNumber
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		String requestNumber = IDataUtil.getString( pipelineCursor, "requestNumber" );
		String partnerName = IDataUtil.getString( pipelineCursor, "partnerName" );
		pipelineCursor.destroy();
		
		try {
		      CxEerpRequest eerpreq = new CxEerpRequest("UNIX");
		      eerpreq.setRequestNumber(requestNumber);
		      eerpreq.setPartnerName(partnerName);
		      eerpreq.setPi91Value("File received OK");
		      String result = cxserver.submitEerpRequest(eerpreq);
		      IDataCursor out = pipeline.getCursor();
		      IDataUtil.put(out, "result", result);
		} catch (Exception e) {
			throw new ServiceException(e); 
		}
		// --- <<IS-END>> ---

                
	}



	public static final void submitTransfer (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(submitTransfer)>> ---
		// @sigtype java 3.5
		// [i] object:0:required cxserver
		// [i] field:0:required OSType {"WINDOWS","UNIX","OS390"}
		// [i] field:0:required fileName
		// [i] field:0:required transferDirection {"Transmit","Receive"}
		// [i] field:0:required partnerName
		// [i] field:0:required localName
		// [i] field:0:required localPassword
		// [i] field:0:required physicalName
		// [i] field:0:required remotePhysicalName
		// [i] field:0:required pi99
		// [i] field:0:required typeOfRequest {"Normal","Inquiry","Hold","Message"}
		// [o] field:1:required result
		IDataCursor pipelineCursor = pipeline.getCursor();
		CxServer cxserver = (CxServer)IDataUtil.get( pipelineCursor, "cxserver" );
		String osType = IDataUtil.getString( pipelineCursor, "OSType" );
		String fileName = IDataUtil.getString( pipelineCursor, "fileName" );
		String transferDirection = IDataUtil.getString( pipelineCursor, "transferDirection" );
		String partnerName = IDataUtil.getString( pipelineCursor, "partnerName" );
		String localName = IDataUtil.getString( pipelineCursor, "localName" );
		String localPassword = IDataUtil.getString( pipelineCursor, "localPassword" );
		String physicalName = IDataUtil.getString( pipelineCursor, "physicalName" );
		String remotePhysicalName = IDataUtil.getString( pipelineCursor, "remotePhysicalName" );
		//String pi99 = IDataUtil.getString( pipelineCursor, "pi99" );
		String typeOfRequest = IDataUtil.getString( pipelineCursor, "typeOfRequest" );
		pipelineCursor.destroy();
		
		try {
		      String[] result = (String[])null;
		      CxTransferRequest treq = new CxTransferRequest(osType);
		      treq.setFileName(fileName);
		      treq.setTransferDirection(transferDirection.charAt(0));
		      treq.setPartnerName(partnerName);
		      treq.setLocalName(localName);
		      treq.setLocalPassword(localPassword);
		      treq.setPhysicalName(physicalName);
		      //treq.setRemotePhysicalName(remotePhysicalName);
		      //treq.setPi99Value(pi99);
		      treq.setTypeOfRequest(typeOfRequest.charAt(0));
		      result = cxserver.submitTransfer(treq);
		IDataCursor out = pipeline.getCursor();
		IDataUtil.put(out, "result", result);
		} catch (Exception e) {
		throw new ServiceException(e);
		}
		// --- <<IS-END>> ---

                
	}
}

